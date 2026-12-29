
package model;

import java.security.SecureRandom;
import java.security.MessageDigest;
import java.security.spec.KeySpec;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import java.util.Base64;

public class PasswordManager {

    // Generate a random salt
    private static byte[] generateSalt() {

        byte[] salt = new byte[16];

        SecureRandom random = new SecureRandom();
        random.nextBytes(salt);

        return salt;
    }

    // Hash password
    public static String hashPassword(String password) {

        byte[] salt = generateSalt();

        try {

            KeySpec spec = new PBEKeySpec(
                password.toCharArray(),
                salt,
                120000,
                256
            );

            SecretKeyFactory factory =
                SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");

            byte[] hash = factory.generateSecret(spec).getEncoded();

            String encodedSalt =
                Base64.getEncoder().encodeToString(salt);

            String encodedHash =
                Base64.getEncoder().encodeToString(hash);

            return encodedSalt + ":" + encodedHash;

        } catch (Exception e) {

            throw new RuntimeException("Password hashing failed", e);
        }
    }

    // Verify password
    public static boolean verifyPassword(
        String enteredPassword,
        String storedPassword
    ) {

        try {

            String[] parts = storedPassword.split(":");

            if (parts.length != 2) {
                return false;
            }

            byte[] salt =
                Base64.getDecoder().decode(parts[0]);

            byte[] storedHash =
                Base64.getDecoder().decode(parts[1]);

            KeySpec spec = new PBEKeySpec(
                enteredPassword.toCharArray(),
                salt,
                120000,
                256
            );

            SecretKeyFactory factory =
                SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");

            byte[] enteredHash =
                factory.generateSecret(spec).getEncoded();

            return MessageDigest.isEqual(storedHash, enteredHash);

        } catch (Exception e) {

            return false;
        }
    }
}
