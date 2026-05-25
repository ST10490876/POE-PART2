
import java.util.Scanner;

public class Message {

    private String recipientNumber;
    private String message;

    Scanner input = new Scanner(System.in);

    public MessageDetsils() {
        System.out.print("Enter recipient number: ");
        recipientNumber = input.nextLine();

        System.out.print("Enter your message: ");
        message = input.nextLine();
    }


    public void displayMessage(String username) {
        System.out.println("/n======= Message details======");
        System.out.println("Logged in user: " + username);
        System.out.println("Recipientt no : " + recipientNumber);
        System.out.println("Message : " + message);
        System.out.println("=======================");
    }


}
