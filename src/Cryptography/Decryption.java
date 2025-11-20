package Cryptography;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;

public class Decryption {
    public static void decrypt(String password, File input_file) throws Exception {

        //Remove .enc since we are decrypting the file
        String outputPath = input_file.getAbsolutePath().replaceFirst("\\.enc$", "");
        File output_file = new File(outputPath);

        try (
                FileInputStream fis = new FileInputStream(input_file);
                FileOutputStream fos = new FileOutputStream(output_file)
        ) {
            // Read salt and IV
            byte[] salt = new byte[32];
            byte[] iv = new byte[16];
            fis.read(salt);
            fis.read(iv);

            // Create key
            SecretKeySpec key = Password.create_key(password, salt);
            IvParameterSpec ivSpec = new IvParameterSpec(iv);

            //Create cypher in decrypt mode
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(Cipher.DECRYPT_MODE, key, ivSpec);

            //Open the cipher input stream
            CipherInputStream cis = new CipherInputStream(fis, cipher);

            //Read 4kb and write decrypted bytes
            byte[] buffer = new byte[4096];
            int bytesRead;

            while ((bytesRead = cis.read(buffer)) != -1) {
                fos.write(buffer, 0, bytesRead);
            }

            //Flush all the output and close
            fos.flush();
            fos.close();
        }

        //Try to delete file after decryption
        if (input_file.delete()) {
            System.out.println("Original file successfully deleted!");
        } else {
            System.out.println("Failed to delete the original file!");
        }
    }
}
