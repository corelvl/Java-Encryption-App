import Handler.Handler;
import Utilities.Utilities;
import static Utilities.Utilities.input_handler;

public class Main {
    public static void main(String[] args) throws Exception {
        while (true) {
            //Initialize variable
            int input_menu = 0;

            Utilities.cls();
            System.out.println("********************************************************************************");
            System.out.println("*                        Encryption App Release 1.0.0                          *");
            System.out.println("********************************************************************************");
            System.out.println("by corelvl https://github.com/corelvl");
            System.out.println("1.Encrypt");
            System.out.println("2.Decrypt");
            System.out.println("3.Exit");

            input_menu = input_handler();

            switch (input_menu) {
                case 1:
                    Handler.get_info_encrypt();
                    break;
                case 2:
                    Handler.get_info_decrypt();
                    break;
                case 3:
                    System.exit(0);
            }
        }
    }
}
