package Utilities;
import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Utilities {
    public static void cls() {
        String osName = System.getProperty("os.name");
        try {
            if (osName.toLowerCase().contains("win")){
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            }
            else {
                new ProcessBuilder("clear").inheritIO().start().waitFor();
            }

        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    public static int  input_handler(){
            Scanner scanner = new Scanner(System.in); //Create a scanner object
            int input = 0;
            System.out.print(">");

            try {
                input = scanner.nextInt();
            }catch (InputMismatchException e){
                Utilities.cls();
                System.out.println("Input has to be a number!");
                System.out.println();
                try {
                    Thread.sleep(3000);
                }catch (InterruptedException ex){
                    throw new RuntimeException(ex);
                }

            }
            return input;
    }

    public static String path_handler(){
        Scanner scanner = new Scanner(System.in); //Create a scanner object
        String input = "";
        System.out.print(">");
        input = scanner.nextLine();
        return input;
    }

    public static String password_handler(){
        Scanner scanner = new Scanner(System.in); //Create a scanner object
        String input = "";
        System.out.print(">");
        input = scanner.nextLine();
        return input;
    }
    public static void password_seperate(String password){
        int password_length = 0;

        System.out.print("-----------------------"); //Print the - for every letter in the question without the password

        password_length = password.length();

        for (int i = 0;i < password_length;i++){
           System.out.print("-");
        }
        System.out.println();
    }

}




