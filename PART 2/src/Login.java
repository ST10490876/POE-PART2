
import java.util.Scanner;

public class Login {

    static Scanner input = new Scanner(System.in);

    public static void login(String storedUsernamme, String storedPassword) {
        System.out.println("/n=================");
        System.out.println("        Login      ");
        System.out.println("===============");

        System.out.print("Username: ");
        String username = input.nextLine();

        System.out.print("Password: ");
        String password = input.nextLine();
        while (true){
            if (username.equals(storedUsername) && password.equals(storedPassword)) {
                System.out.println("nWelcome back, " + "! Great to see you again.");
                Messaging.startchat();
                MessageDetails details = new MessageDetails();
                details.displayMessage(username);
                break;

            } else {
                System.out.println("/nIncorrect username or password.");
                System.out.print("Username: ");
                username = input.nextLine();
                System.out.print("Password: ");
                password = input.nextLine();
            }
        }
    }




}
