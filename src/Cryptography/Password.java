package Cryptography;
import javax.crypto.*;
import javax.crypto.spec.*;

public class Password {
    public static SecretKeySpec create_key(String password, byte[] salt) throws Exception{
        //Key specification
        PBEKeySpec spec = new PBEKeySpec(password.toCharArray(),salt,1000000,256);
        //Pick an algorithm
        SecretKeyFactory factory = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");
        //Generate the key
        byte[] key_bytes = factory.generateSecret(spec).getEncoded();
        return new SecretKeySpec(key_bytes,"AES");
    }
}
