package Cryptography;
import javax.crypto.Cipher;
import javax.crypto.CipherOutputStream;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.security.SecureRandom;

public class Encryption {
    public static void encrypt(String password, File input_file) throws Exception {
        SecureRandom random = new SecureRandom();

        //Create the arrays and fill them
        byte salt[] = new byte[32];
        byte iv[] = new byte[16];
        random.nextBytes(salt);
        random.nextBytes(iv);

        //Create the key
        SecretKeySpec key = Password.create_key(password, salt);
        IvParameterSpec ivSpec = new IvParameterSpec(iv);

        //Get the padding and initialize the cipher
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(Cipher.ENCRYPT_MODE, key,ivSpec);

        //Create a new file
        File output_file = new File(input_file.getAbsoluteFile() + ".enc");

        //Try () will close everything in () after it's done
        try (
                FileInputStream fis = new FileInputStream(input_file);
                FileOutputStream fos = new FileOutputStream(output_file);
                CipherOutputStream cos = new CipherOutputStream(fos, cipher);
                )
        {
            //Write salt and iv to the file so we can decrypt it later.
            fos.write(salt);
            fos.write(iv);

            //This part will read 4kb of data put this data into the buffer encrypt and write it.
            //It's good for bigger files as we don't have to load whole file into memory.

            byte[] buffer = new byte[4096];
            int bytesRead;

            while ((bytesRead = fis.read(buffer)) != -1){ //-1 Is EOF value (End of a file)
                cos.write(buffer,0,bytesRead);
            }
            //Safety first always flush and close
            cos.flush();
            cos.close();

        }

        //Remove the original file and leave the encrypted one
        if (input_file.delete()){
            System.out.println("Original file successfully deleted!");
        }
        else {
            System.out.println("Failed to delete the original file!");
        }

    }
}
