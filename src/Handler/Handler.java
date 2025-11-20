package Handler;
import Cryptography.Decryption;
import Cryptography.Encryption;
import Utilities.Utilities;
import static Utilities.Utilities.input_handler;
import static Utilities.Utilities.path_handler;
import java.io.File;

public class Handler {
    public static void get_info_encrypt() throws Exception {
        while (true) {
           int input = 0;
            String password = "";

            Utilities.cls();
            System.out.println("========================================");
            System.out.println("Provide a password used for encryption");
            System.out.println("=======================================");
            password = Utilities.password_handler();

            Utilities.cls();
            System.out.println("========================================");
            System.out.println("Are you sure that's the right password?");
            System.out.println("=======================================");
            System.out.println("Password in brackets [" + password + "]");

            Utilities.password_seperate(password);

            System.out.println("1.Yes");
            System.out.println("2.No");

            input = input_handler();

            switch (input){
                case 1:
                    encrypt_file(password);
                    break;
                case 2:
                    continue;
            }
        }
    }

    public static void get_info_decrypt() throws InterruptedException {
        while (true) {
            int input = 0;
            String password = "";

            Utilities.cls();
            System.out.println("======================================");
            System.out.println("Provide a password used for decryption");
            System.out.println("======================================");
            password = Utilities.password_handler();

            Utilities.cls();
            System.out.println("========================================");
            System.out.println("Are you sure that's the right password?");
            System.out.println("=======================================");
            System.out.println("Password in brackets [" + password + "]");

            Utilities.password_seperate(password);

            System.out.println("1.Yes");
            System.out.println("2.No");

            input = input_handler();

            switch (input){
                case 1:
                    decrypt_file(password);
                    break;
                case 2:
                    continue;
            }
        }
    }


    public static void encrypt_file(String password) throws Exception {
        while (true) {
            Utilities.cls();

            int input = 0;
            String path = "";

            System.out.println("=================================================");
            System.out.println("Please provide the file path to encrypt the file");
            System.out.println("=================================================");

            path = path_handler();
            File file = new File(path);

            Utilities.cls();
            System.out.println("=====================================================================");
            System.out.println("Is this the correct path?");
            System.out.println("PATH:" + path);
            System.out.println("WARNING:IF YOU PICK YES FILE IN THE FOLLOWING PATH WILL GET ENCRYPTED");
            System.out.println("=====================================================================");
            System.out.println("1.Yes");
            System.out.println("2.No");

            input = input_handler();
            switch (input){
                case 1:
                    Utilities.cls();
                    System.out.println("==================================================================");
                    System.out.println("Please wait while program generates a key and encrypts the file...");
                    System.out.println("==================================================================");

                    try {
                        Encryption.encrypt(password,file);
                    } catch (Exception e) {
                        System.err.println("ERROR:"+ e.getMessage());
                        e.printStackTrace();

                        System.out.println("Provide any input to exit.");
                        input_handler(); //Call input handler so program doesn't just exit
                        System.exit(1);
                    }

                    Utilities.cls();
                    System.out.println("===========");
                    System.out.println("Encrypted!");
                    System.out.println("===========");

                    System.out.println("Exiting in 3 seconds!");
                    Thread.sleep(3000);
                    System.exit(0);
                case 2:
                    continue;
            }
        }
    }

    public static void decrypt_file(String password) throws InterruptedException {
        while (true) {
            Utilities.cls();

            int input = 0;
            String path = "";

            System.out.println("=================================================");
            System.out.println("Please provide the file path to decrypt the file");
            System.out.println("=================================================");

            path = path_handler();
            File file = new File(path);

            Utilities.cls();
            System.out.println("=====================================================================");
            System.out.println("Is this the correct path?");
            System.out.println("PATH:" + path);
            System.out.println("WARNING:IF YOU PICK YES FILE IN THE FOLLOWING PATH WILL GET DECRYPTED");
            System.out.println("=====================================================================");
            System.out.println("1.Yes");
            System.out.println("2.No");

            input = input_handler();
            switch (input){
                case 1:
                    Utilities.cls();
                    System.out.println("==================================================================");
                    System.out.println("Please wait while program generates a key and decrypts the file...");
                    System.out.println("==================================================================");

                    try {
                        Decryption.decrypt(password,file);
                    } catch (Exception e) {
                        System.err.println("ERROR:"+ e.getMessage());
                        e.printStackTrace();

                        System.out.println("Provide any input to exit.");
                        input_handler(); //Call input handler so program doesn't just exit
                        System.exit(1);
                    }

                    Utilities.cls();
                    System.out.println("==========");
                    System.out.println("Decrypted!");
                    System.out.println("==========");

                    System.out.println("Exiting in 3 seconds!");
                    Thread.sleep(3000);
                    System.exit(0);
                case 2:
                    continue;
            }
        }
    }
}
