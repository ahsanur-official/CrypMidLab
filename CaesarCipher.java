package com.mycompany.cryptography;

public class CaesarCipher {

    public static String encrypt(String text, int shift) {
        StringBuilder result = new StringBuilder();

        for (char c : text.toCharArray()) {
            if (Character.isUpperCase(c)) {
                char ch = (char) (((c - 'A' + shift) % 26) + 'A');
                result.append(ch);
            } else if (Character.isLowerCase(c)) {
                char ch = (char) (((c - 'a' + shift) % 26) + 'a');
                result.append(ch);
            } else {
                result.append(c);
            }
        }

        return result.toString();
    }

    public static String decrypt(String text, int shift) {
        return encrypt(text, 26 - (shift % 26));
    }

    public static void bruteForce(String cipherText) {
        for (int i = 0; i < 26; i++) {
            String attempt = decrypt(cipherText, i);
            System.out.println("Shift " + i + ": " + attempt);
        }
    }

    public static void main(String[] args) {
        String message = "Ahsanur!";
        int shift = 3;

        String encrypted = encrypt(message, shift);
        String decrypted = decrypt(encrypted, shift);

        System.out.println("Original:  " + message);
        System.out.println("Encrypted: " + encrypted);
        System.out.println("Decrypted: " + decrypted);

        System.out.println("\nBrute Force Results:");

        bruteForce(encrypted);
    }
}
