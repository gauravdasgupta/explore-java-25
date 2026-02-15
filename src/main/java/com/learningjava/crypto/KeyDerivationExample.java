package com.learningjava.crypto;

import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

/**
 * Java 25 – Key Derivation Function API (JEP 510, final).
 * Standard API for PBKDF2, scrypt, etc. – derive keys from passwords.
 */
public class KeyDerivationExample {

    public static void main(String[] args) throws Exception {
        char[] password = "your-secret-password".toCharArray();
        byte[] salt = "random-salt".getBytes();
        int iterations = 65536;
        int keyLength = 256;

        PBEKeySpec spec = new PBEKeySpec(password, salt, iterations, keyLength);
        SecretKeyFactory factory = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");
        SecretKey key = factory.generateSecret(spec);

        System.out.println("Algorithm: " + key.getAlgorithm());
        System.out.println("Format: " + key.getFormat());
    }
}
