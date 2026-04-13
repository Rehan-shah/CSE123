
// Rehan
// 11/03/2025
// CSE 123
// C2
// TA: Aidan Suen 
import java.util.*;
import java.awt.*;

/**
 * This class represents a Mondrian painting generator. It can create two types
 * of Mondrian paintings using a palette of yellow, red, cyan, and white. The
 * "basic" painting uses purely random colors, while the "complex" painting uses
 * colors weighted by their location on the canvas.
 */
public class Mondrian {
    private static final int MIN_WIDTH = 300;
    private static final int MIN_HEIGHT = 300;
    private static final int BORDER_WIDTH = 1;
    private static final int MIN_SUBREGION_HEIGHT = 10 + BORDER_WIDTH * 2;
    private static final int MIN_SUBREGION_WIDTH = 10 + BORDER_WIDTH * 2;
    private static final Color BLANK_COLOR = new Color(0, 0, 0);
    private static final Color[] PALETTE = { Color.CYAN, Color.RED, Color.YELLOW, Color.WHITE };
    private static final Color[] QUAD_ONE_COLORS = { Color.YELLOW, Color.YELLOW, BLANK_COLOR };
    private static final Color[] QUAD_TWO_COLORS = { Color.CYAN, Color.CYAN, Color.CYAN,
            BLANK_COLOR };
    private static final Color[] QUAD_THREE_COLORS = { Color.WHITE, BLANK_COLOR, BLANK_COLOR };
    private static final Color[] QUAD_FOUR_COLORS = { Color.RED, BLANK_COLOR };
    private static final Random RND = new Random();

    /**
     * Behavior: Constructs a new Mondrian object.
     */
    public Mondrian() {

    }

    /**
     * Behavior: Paints a "basic" Mondrian painting on the given canvas. A basic
     * painting consists of regions filled with purely random colors chosen from
     * the palette {CYAN, RED, YELLOW, WHITE}.
     * Parameters: pixels: the 2D array of colors representing the canvas.
     * Exceptions: IllegalArgumentException if the canvas is null or its
     * dimensions are smaller than the minimum required dimensions.
     */
    public void paintBasicMondrian(Color[][] pixels) {
        if (pixels == null || pixels.length < MIN_HEIGHT || pixels[0].length < MIN_WIDTH) {
            throw new IllegalArgumentException();
        }

        paintMondrian(pixels, 0, pixels[0].length, 0, pixels.length, true);
    }

    /**
     * Behavior: Paints a "complex" Mondrian painting on the given canvas. A complex
     * painting consists of regions filled with colors from the palette {CYAN, RED,
     * YELLOW, WHITE}, where the color choice is weighted based on the region's
     * quadrant on the canvas.
     * Parameters: pixels: the 2D array of colors representing the canvas.
     * Exceptions: IllegalArgumentException if the canvas is null or its
     * dimensions are smaller than the minimum required dimensions.
     */
    public void paintComplexMondrian(Color[][] pixels) {
        if (pixels == null || pixels.length < MIN_HEIGHT || pixels[0].length < MIN_WIDTH) {
            throw new IllegalArgumentException();
        }

        paintMondrian(pixels, 0, pixels[0].length, 0, pixels.length, false);
    }

    /**
     * Behavior: Returns a random color from the set {CYAN, RED, YELLOW, WHITE}.
     * Returns: A random Color object from the predefined palette.
     */
    private Color getRndColor() {
        return PALETTE[RND.nextInt(PALETTE.length)];
    }

    /**
     * Behavior: If the given color is the blank color, it returns a random
     * color from the palette. Otherwise, it returns the original color.
     * Parameters: color: the color to check.
     * Returns: A non-blank color from the palette {CYAN, RED, YELLOW, WHITE}.
     */
    private Color removeBlankColor(Color color) {
        if (color.equals(BLANK_COLOR))
            return getRndColor();

        return color;
    }

    /**
     * Behavior: Picks a color from the palette {CYAN, RED, YELLOW, WHITE} based
     * on the location of the region. The canvas is divided into four quadrants,
     * and each quadrant has a different probability distribution for the colors.
     * Parameters:
     * startX: the starting x-coordinate of the region.
     * startY: the starting y-coordinate of the region.
     * width: the width of the canvas.
     * height: the height of the canvas.
     * Returns: A color from the palette, weighted by the region's location.
     */
    private Color pickLocationWeightedColor(int startX, int startY, int width, int height) {
        boolean isLeft = startX < width / 2.0;
        boolean isTop = startY < height / 2.0;

        if (isTop && isLeft)
            return removeBlankColor(QUAD_ONE_COLORS[RND.nextInt(QUAD_ONE_COLORS.length)]);
        if (isTop)
            return removeBlankColor(QUAD_TWO_COLORS[RND.nextInt(QUAD_TWO_COLORS.length)]);
        if (isLeft)
            return removeBlankColor(QUAD_THREE_COLORS[RND.nextInt(QUAD_THREE_COLORS.length)]);

        return removeBlankColor(QUAD_FOUR_COLORS[RND.nextInt(QUAD_FOUR_COLORS.length)]);
    }

    /**
     * Behavior: Recursively divides the canvas into smaller regions and fills
     * them with colors from the palette {CYAN, RED, YELLOW, WHITE}.
     * Parameters:
     * pixels: the 2D array of colors representing the canvas.
     * startX: the starting x-coordinate of the region to paint.
     * endX: the ending x-coordinate of the region to paint.
     * startY: the starting y-coordinate of the region to paint.
     * endY: the ending y-coordinate of the region to paint.
     * isBasic: true for a basic painting (purely random colors),
     * false for a complex painting (location-weighted colors).
     */
    private void paintMondrian(Color[][] pixels, int startX, int endX, int startY, int endY,
            boolean isBasic) {

        if ((endX - startX) >= pixels[0].length / 4 && (endY - startY) >= pixels.length / 4) {
            int vLine = RND.nextInt(endX - startX - MIN_SUBREGION_WIDTH * 2)
                    + MIN_SUBREGION_WIDTH;
            int hLine = RND.nextInt(endY - startY - MIN_SUBREGION_HEIGHT * 2)
                    + MIN_SUBREGION_HEIGHT;

            paintMondrian(pixels, startX, startX + vLine, startY, startY + hLine, isBasic);
            paintMondrian(pixels, startX + vLine, endX, startY, startY + hLine, isBasic);
            paintMondrian(pixels, startX, startX + vLine, startY + hLine, endY, isBasic);
            paintMondrian(pixels, startX + vLine, endX, startY + hLine, endY, isBasic);
        } else if ((endX - startX) >= (pixels[0].length / 4)) {
            int hLine = RND.nextInt(endX - startX - MIN_SUBREGION_WIDTH * 2)
                    + MIN_SUBREGION_WIDTH;
            paintMondrian(pixels, startX, startX + hLine, startY, endY, isBasic);
            paintMondrian(pixels, startX + hLine, endX, startY, endY, isBasic);
        } else if ((endY - startY) >= (pixels.length / 4)) {
            int vLine = RND.nextInt(endY - startY - MIN_SUBREGION_HEIGHT * 2)
                    + MIN_SUBREGION_HEIGHT;
            paintMondrian(pixels, startX, endX, startY, startY + vLine, isBasic);
            paintMondrian(pixels, startX, endX, startY + vLine, endY, isBasic);
        } else {
            Color selected = isBasic ? getRndColor()
                    : pickLocationWeightedColor(startX, startY, pixels[0].length, pixels.length);

            if (startY == 0)
                startY += BORDER_WIDTH;

            if (startX == 0)
                startX += BORDER_WIDTH;

            for (int i = startX; i < endX - BORDER_WIDTH; i++) {
                for (int j = startY; j < endY - BORDER_WIDTH; j++) {
                    pixels[j][i] = selected;
                }
            }
        }
    }

}