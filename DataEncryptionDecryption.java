import java.util.Scanner;

public class DataEncryptionDecryption {
    // Demonstration only: Caesar shift is not secure encryption.
    static String encrypt(String text, int key) {
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);

            if (ch >= 'A' && ch <= 'Z') {
                ch = (char) ('A' + (ch - 'A' + key) % 26);
            } else if (ch >= 'a' && ch <= 'z') {
                ch = (char) ('a' + (ch - 'a' + key) % 26);
            }
            result.append(ch);
        }
        return result.toString();
    }

    static String decrypt(String encryptedText, int key) {
        return encrypt(encryptedText, 26 - (key % 26));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a message: ");
        String message = sc.nextLine();

        System.out.print("Enter encryption key (0-25): ");
        int key = sc.nextInt();

        if (key < 0 || key > 25) {
            System.out.println("Key must be between 0 and 25.");
        } else {
            String encrypted = encrypt(message, key);
            String decrypted = decrypt(encrypted, key);

            System.out.println("Encrypted message: " + encrypted);
            System.out.println("Decrypted message: " + decrypted);
        }

        sc.close();
    }
}
