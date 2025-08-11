package service;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import java.util.Base64;

public class EncryptionService{
    private static final String key = "AES128KeySecret!";
    
    public static String encrypt(String message) throws Exception {
        SecretKeySpec aesKey = new SecretKeySpec(key.getBytes(), "AES");
        Cipher cipher = Cipher.getInstance("AES");
        cipher.init(Cipher.ENCRYPT_MODE, aesKey);
        byte[] encrypted = cipher.doFinal(message.getBytes());
        return Base64.getEncoder().encodeToString(encrypted);
    }
    
    public static String decrypt(String encrypted) throws Exception{
          SecretKeySpec aesKey = new SecretKeySpec(key.getBytes(), "AES");
          Cipher cipher = Cipher.getInstance("AES");
          cipher.init(Cipher.DECRYPT_MODE, aesKey);
          byte[] decrypted = cipher.doFinal(Base64.getDecoder().decode(encrypted));
          return new String(decrypted);
    }
}