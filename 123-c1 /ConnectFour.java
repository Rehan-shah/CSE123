// Rehan Shah
// October 14, 2025
// CSE 123
// C1: Abstract Strategy Games
// TA: Aidan Suen

import java.util.*;

// A class to represent a game of Connect Four that extends the
// AbstractStrategyGame class. Players take turns dropping tokens into
// columns, and the first to connect four in a row horizontally,
// vertically, or diagonally wins.
public class ConnectFour extends AbstractStrategyGame {
    private static final int COLUMNS = 7;
    private static final int ROWS = 6;
    public static final int TIE = 0;
    public static final int GAME_IS_OVER = -1;
    public static final int GAME_NOT_OVER = -1;
    private int[][] board;
    private Point lastMove;
    private int[] columnHeights;

    // Constructor
    // Behavior:
    // - Initializes a new Connect Four game with an empty 6x7 board
    public ConnectFour() {
        this.board = new int[ROWS][COLUMNS];
        lastMove = new Point(-1, -1); // No moves made yet
        this.columnHeights = new int[COLUMNS];
    }

    // Behavior:
    // - Reads the move from the Scanner input and returns it as a string.
    // Parameters:
    // - input: the Scanner used to read the user's input.
    // Returns:
    // - String: the column number entered by the user.
    // Exceptions:
    // - IllegalArgumentException: if input is null.
    public String getMove(Scanner input) {
        if (input == null) {
            throw new IllegalArgumentException("Invalid input");
        }

        System.out.print("Column? ");
        return Integer.toString(input.nextInt());
    }

    // Behavior:
    // - Provides instructions on how to play Connect Four.
    // Returns:
    // - String: the game instructions.
    public String instructions() {
        String result = "";
        result += "Welcome to Connect Four!\n";
        result += "Player 1 is represented by 1 and goes first. Player 2 is represented by 2.\n";
        result += "On your turn, choose a column number (1–7) to drop your token.\n";
        result += "Tokens always fall to the lowest available space in that column.\n";
        result += "The first player to connect four of their tokens horizontally, vertically,\n";
        result += "or diagonally wins the game.\n";
        result += "If the board becomes full before either player connects four, "
                + "the game ends in a tie.";
        return result;
    }

    // Behavior:
    // - Drops the current player's token into the specified column at the lowest
    // available row.
    // Parameters:
    // - input: the string representing of the column number (1-based).
    // Exceptions:
    // - IllegalArgumentException: if the column is out of bounds (bounds are 1 to
    // 7) ,the column is full or the input is null.
    public void makeMove(String input) {
        if (input == null) {
            throw new IllegalArgumentException("Input cannot be null");
        }

        int col = Integer.parseInt(input.trim()) - 1;
        int currentPlayer = getNextPlayer();

        if (col < 0 || col >= COLUMNS) {
            throw new IllegalArgumentException("Column out of range: " + (col + 1));
        }

        if (columnHeights[col] >= ROWS) {
            throw new IllegalArgumentException("Column " + (col + 1) + " is full");
        }

        int row = columnHeights[col];
        board[row][col] = currentPlayer;
        columnHeights[col]++;

        lastMove.set(col, row);
    }

    // Behavior:
    // - Generates a string representation of the current board state, printing rows
    // from bottom to top,
    // with current player's turn indicated or the text "game over" at the end.
    // Number 1 in board means that place belong token of player and 2 or , and zero
    // for empty
    // Returns:
    // - String: the formatted board display.
    public String toString() {
        String result = "";

        for (int i = ROWS - 1; i >= 0; i--) {
            for (int j = 0; j < COLUMNS; j++) {
                result += "|" + board[i][j] + " ";
            }
            result += "|\n";
        }

        if (getNextPlayer() == GAME_IS_OVER) {
            return result + "Game Over";
        }
        result += "Currently Player " + getNextPlayer() + " turn";

        return result;
    }

    // Behavior:
    // - Checks if the last move resulted in a win for the current player in any
    // direction (vertical, horizontal or diagonal), or if the board is full (tie),
    // or if game is not over
    // Returns:
    // - int: 1 if player 1 won, 2 if player 2 won, 0 if tie, -1 if game not over.
    public int getWinner() {
        int currentNum = getLastPlayerToken();
        if (currentNum == 0) {
            return -1;
        }

        int[][] directions = { { 0, 1 }, { 1, 0 }, { 1, 1 }, { 1, -1 } };

        int startX = lastMove.getX();
        int startY = lastMove.getY();

        for (int[] dir : directions) {
            int count = 1;
            count += countTokens(startX, startY, dir[0], dir[1], currentNum);
            count += countTokens(startX, startY, -dir[0], -dir[1], currentNum);

            if (count >= 4) {
                return currentNum;
            }
        }

        if (isTie()) {
            return TIE;
        }

        return GAME_NOT_OVER;
    }

    // Behavior:
    // calculates the index of which player's turn it is or -1 when the game is
    // over.
    // Returns:
    // - int: 1 for player 1, 2 for player 2, -1 if game is over.
    public int getNextPlayer() {
        if (getWinner() != GAME_NOT_OVER) {
            return GAME_IS_OVER;
        }
        return (getLastPlayerToken() % 2) + 1;
    }

    // Behavior:
    // - Retrieves the token of the player who made the most recent move.
    // Returns:
    // - int: the token value (1, 2) of the player who made the last move and 0
    // before the first move is played.
    private int getLastPlayerToken() {
        if (lastMove.getX() == -1 && lastMove.getY() == -1) {
            return 0;
        }
        return board[lastMove.getY()][lastMove.getX()];
    }

    // Behavior:
    // - Checks if the game ended in a Tie.
    // Returns:
    // - boolean: true if ended in Tie, false otherwise.
    private boolean isTie() {
        for (int row : columnHeights) {
            if (row != ROWS) {
                return false;
            }
        }
        return true;
    }

    // Behavior:
    // - Counts consecutive tokens of the given type in the specified direction from
    // the starting position.
    // Parameters:
    // - x, y: starting column and row coordinates.
    // - dx, dy: direction deltas for columns and rows.
    // - token: the player token to count.
    // Returns:
    // - int: the number of consecutive matching tokens.
    private int countTokens(int x, int y, int dx, int dy, int token) {
        int count = 0;
        x += dx;
        y += dy;
        while (x >= 0 && x < COLUMNS && y >= 0 && y < ROWS && board[y][x] == token) {
            count++;
            x += dx;
            y += dy;
        }
        return count;
    }

    // Private class to represent a point in terms of x and y coordinates
    private static class Point {
        private int x;
        private int y;

        // Behavior:
        // - Creates a Point with the given coordinates.
        // Parameters:
        // - x, y: the initial column and row values.
        public Point(int x, int y) {
            set(x, y);
        }

        // Behavior:
        // - Updates the Point's coordinates.
        // Parameters:
        // - x, y: the new column and row values.
        public void set(int x, int y) {
            this.x = x;
            this.y = y;
        }

        // Behavior:
        // - Returns the x (column) coordinate.
        // Returns:
        // - int: the x value.
        public int getX() {
            return x;
        }

        // Behavior:
        // - Returns the y (row) coordinate.
        // Returns:
        // - int: the y value.
        public int getY() {
            return y;
        }
    }
}