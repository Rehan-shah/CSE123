import java.util.*;
// Rehan Snehal Shah
// October 17, 2025
// CSE 123
// P0: Ciphers
// TA: Aidan Suen

// A general-purpose cipher that encrypts messages by swapping each character with a
// substitute character defined in a custom alphabet.
class Substitution extends Cipher {

    private String encoding;

    // Behavior: Constructs a Substitution cipher with a null encoding.
    // Requires setEncoding to be called before encryption or decryption.
    public Substitution() {
        // encoding remains null
    }

    // Behavior: Creates a Substitution cipher.
    // Parameters: encoding - A string representing the custom alphabet to be used
    // for substitutions.
    // Exceptions: IllegalArgumentException if the encoding string is null,
    // has a length different from the total number of characters,
    // contains characters outside the allowed range, or has duplicate characters.
    public Substitution(String encoding) throws IllegalArgumentException {
        setEncoding(encoding);
    }

    // Behavior: Sets the custom alphabet (encoding) to be used for substitutions.
    // Parameters: encoding - A string representing the new custom alphabet.
    // Exceptions: IllegalArgumentException if the encoding string is null, has a
    // length different from the total number of characters, contains characters
    // outside the allowed range, or has duplicate characters.
    public void setEncoding(String encoding) throws IllegalArgumentException {

        if (encoding == null) {
            throw new IllegalArgumentException("Encoding string cannot be null.");
        }

        if (encoding.length() != Cipher.TOTAL_CHARS) {
            throw new IllegalArgumentException("Encoding string has an incorrect length.");
        }

        Set<Character> seen = new HashSet<>();
        for (int i = 0; i < encoding.length(); i++) {
            char currentChar = encoding.charAt(i);

            if (!Cipher.isCharInRange(currentChar)) {
                throw new IllegalArgumentException("Encoding string contains characters" +
                        " outside the valid range.");
            }

            if (!seen.add(currentChar)) {
                throw new IllegalArgumentException("Encoding string contains" +
                        " duplicate characters.");
            }
        }
        this.encoding = encoding;
    }

    // Behavior: Encrypts the input using the previously set custom alphabet.
    // Parameters: input - The plaintext, which must be non-null and contain
    // characters
    // within the encodable range.
    // Returns: The ciphertext string.
    // Exceptions: IllegalStateException if the encoding has not been set;
    // IllegalArgumentException if the input string is null.
    public String encrypt(String input) throws IllegalStateException, IllegalArgumentException {
        if (encoding == null) {
            throw new IllegalStateException("Encoding has not been set.");
        }

        if (input == null) {
            throw new IllegalArgumentException("Input string cannot be null.");
        }

        String result = "";

        for (int i = 0; i < input.length(); i++) {
            result += this.encoding.charAt((int) input.charAt(i) - Cipher.MIN_CHAR);
        }

        return result;
    }

    // Behavior: Decrypts the input using the previously set custom alphabet.
    // Parameters: input - The ciphertext, which must be non-null and contain
    // characters
    // within the encodable range.
    // Returns: The plaintext string.
    // Exceptions: IllegalStateException if the encoding has not been set;
    // IllegalArgumentException if the input string is null.
    public String decrypt(String input) throws IllegalStateException, IllegalArgumentException {
        if (encoding == null) {
            throw new IllegalStateException("Encoding has not been set.");
        }

        if (input == null) {
            throw new IllegalArgumentException("Input string cannot be null.");
        }

        String result = "";

        for (int i = 0; i < input.length(); i++) {
            result += (char) (this.encoding.indexOf(input.charAt(i)) + Cipher.MIN_CHAR);
        }

        return result;
    }
}
