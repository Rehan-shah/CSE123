// Rehan Snehal Shah
// October 17, 2025
// CSE 123
// P0: Ciphers
// TA: Aidan Suen

// Encrypts messages using a keyword. The keyword scrambles the alphabet in a unique
// way, and this scrambled alphabet is then used to substitute each character in the
// original message.
public class CaesarKey extends Substitution {

    // Behavior: Constructs a CaesarKey cipher by creating an encoding string from
    // the key and passing it to the Substitution class.
    // Parameters: key - The keyword to use for generating the substitution pattern.
    // Exceptions: IllegalArgumentException if the key is null, or contains
    // characters outside the encodable range, or has duplicate characters.
    public CaesarKey(String key) throws IllegalArgumentException {
        super();
        if (key == null) {
            throw new IllegalArgumentException("Key cannot be null.");
        }
        String encoding = key;
        for (int i = 0; i < Cipher.TOTAL_CHARS; i++) {
            char letter = (char) (Cipher.MIN_CHAR + i);
            if (!key.contains("" + letter)) {
                encoding += letter;
            }
        }
        super.setEncoding(encoding);
    }

}