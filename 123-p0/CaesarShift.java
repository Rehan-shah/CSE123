// Rehan Snehal Shah
// October 17, 2025
// CSE 123
// P0: Ciphers
// TA: Aidan Suen

// Encrypts messages by shifting each letter of the alphabet forward by a set number
// of places. For example, with a shift of 3, 'A' becomes 'D'.
public class CaesarShift extends Substitution {

    // Behavior: Constructs a CaesarShift cipher by creating a shifted encoding
    // string and passing it to the Substitution class.
    // Parameters: shift - The number of places to shift characters forward.
    // Exceptions: IllegalArgumentException if the shift amount is negative.
    public CaesarShift(int shift) throws IllegalArgumentException {
        super();

        if (shift < 0) {
            throw new IllegalArgumentException("Shift amount must be non-negative.");
        }

        shift %= Cipher.TOTAL_CHARS;
        String encoding = "";
        for (int i = 0; i < Cipher.TOTAL_CHARS; i++) {
            encoding += (char) (Cipher.MIN_CHAR + (i + shift) % Cipher.TOTAL_CHARS);
        }

        super.setEncoding(encoding);
    }
}
