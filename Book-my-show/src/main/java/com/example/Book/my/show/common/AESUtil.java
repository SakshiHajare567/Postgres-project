package com.example.Book.my.show.common;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;


import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import java.util.Base64;

@Component
public class AESUtil {

//    private static final String SECRET_KEY = "1234567890123456"; // 16 chars
//
//    // 🔒 Encrypt
//    public static String encrypt(String password) {
//        try {
//            SecretKeySpec key = new SecretKeySpec(SECRET_KEY.getBytes(), "AES");
//
//            Cipher cipher = Cipher.getInstance("AES");
//            cipher.init(Cipher.ENCRYPT_MODE, key);
//
//            byte[] encrypted = cipher.doFinal(password.getBytes());
//
//            return Base64.getEncoder().encodeToString(encrypted);
//
//        } catch (Exception e) {
//            throw new RuntimeException("Error while encrypting", e);
//        }
//    }
//
//    // 🔓 Decrypt
//    public static String decrypt(String encryptedPassword) {
//        try {
//            SecretKeySpec key = new SecretKeySpec(SECRET_KEY.getBytes(), "AES");
//
//            Cipher cipher = Cipher.getInstance("AES");
//            cipher.init(Cipher.DECRYPT_MODE, key);
//
//            byte[] decoded = Base64.getDecoder().decode(encryptedPassword);
//
//            return new String(cipher.doFinal(decoded));
//
//        } catch (Exception e) {
//            throw new RuntimeException("Error while decrypting", e);
//        }
//    }


    @Autowired
    private AESConfig aesConfig;

    private SecretKeySpec getKey() {
        return new SecretKeySpec(aesConfig.getSecretKey().getBytes(), "AES");
    }

    // 🔒 Encrypt
    public String encrypt(String password) {
        try {
            Cipher cipher = Cipher.getInstance("AES");
            cipher.init(Cipher.ENCRYPT_MODE, getKey());

            byte[] encrypted = cipher.doFinal(password.getBytes());

            return Base64.getEncoder().encodeToString(encrypted);

        } catch (Exception e) {
            throw new RuntimeException("Encrypt error", e);
        }
    }

    // 🔓 Decrypt
    public String decrypt(String encryptedPassword) {
        try {
            Cipher cipher = Cipher.getInstance("AES");
            cipher.init(Cipher.DECRYPT_MODE, getKey());

            byte[] decoded = Base64.getDecoder().decode(encryptedPassword);

            return new String(cipher.doFinal(decoded));

        } catch (Exception e) {
            throw new RuntimeException("Decrypt error", e);
        }
    }
}