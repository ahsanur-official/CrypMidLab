public package com.mycompany.cryptography;

import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import java.security.NoSuchAlgorithmException;
import java.security.InvalidKeyException;

import java.util.Base64;


public class DES_Algorithm {

    public static void main(String[] args)
            throws NoSuchAlgorithmException, NoSuchPaddingException,
            InvalidKeyException, IllegalBlockSizeException, BadPaddingException {

        // String to encrypt
        String msg = "DES Implementation in Java!!!";
        byte[] myMsg = msg.getBytes();

        // Generate DES key
        KeyGenerator myKey = KeyGenerator.getInstance("DES");
        SecretKey desKey = myKey.generateKey();

        // Initialize Cipher
        Cipher cipher = Cipher.getInstance("DES");

        // ENCRYPTION
        cipher.init(Cipher.ENCRYPT_MODE, desKey);
        byte[] encryptedBytes = cipher.doFinal(myMsg);

        // Convert encrypted bytes to Base64 (important fix)
        String encryptedMsg = Base64.getEncoder().encodeToString(encryptedBytes);

        // DECRYPTION
        cipher.init(Cipher.DECRYPT_MODE, desKey);
        byte[] decryptedBytes = cipher.doFinal(Base64.getDecoder().decode(encryptedMsg));

        String decryptedMsg = new String(decryptedBytes);

        // Output
        System.out.println("Original Message : " + msg);
        System.out.println("Encrypted Message: " + encryptedMsg);
        System.out.println("Decrypted Message: " + decryptedMsg);
    }
}
{
    
}
