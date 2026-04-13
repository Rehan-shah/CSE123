import java.util.*;
// Rehan Snehal Shah
// October 17, 2025
// CSE 123
// P0: Ciphers
// TA: Aidan Suen

// Implements a composite cipher: applies a sequence of ciphers in order for encryption
// and in reverse order for decryption.
public class MultiCipher extends Cipher {

    private List<Cipher> ciphers;

    // Behavior: Constructs a MultiCipher with the provided list of ciphers.
    // Parameters: ciphers - A non-null list of Cipher instances.
    // Exceptions: IllegalArgumentException if the list of ciphers is null.
    public MultiCipher(List<Cipher> ciphers) throws IllegalArgumentException {
        if (ciphers == null) {
            throw new IllegalArgumentException("List of ciphers cannot be null.");
        }
        this.ciphers = ciphers;
    }

    // Behavior: Encrypts the given plaintext by applying each cipher in the
    // sequence provided during construction.
    // Parameters: input - The plaintext string to be encrypted. Must be non-null
    // and contain only characters within the encodable range.
    // Returns: The resulting ciphertext string after all ciphers have been
    // applied.
    // Exceptions: IllegalArgumentException if the input string is null.
    public String encrypt(String input) {
        if (input == null) {
            throw new IllegalArgumentException("Input string cannot be null.");
        }
        String current = input;

        for (Cipher cipher : ciphers) {
            current = cipher.encrypt(current);
        }

        return current;
    }

    // Behavior: Decrypts the given ciphertext by applying each cipher in the
    // reverse of the sequence provided during construction.
    // Parameters: input - The ciphertext string to be decrypted. Must be non-null
    // and contain only characters within the encodable range.
    // Returns: The resulting plaintext after all ciphers have been applied in
    // reverse.
    // Exceptions: IllegalArgumentException if the input string is null.
    public String decrypt(String input) throws IllegalArgumentException {
        if (input == null) {
            throw new IllegalArgumentException("Input string cannot be null.");
        }
        String current = input;

        for (int i = ciphers.size() - 1; i >= 0; i--) {
            current = ciphers.get(i).decrypt(current);
        }

        return current;
    }
}
