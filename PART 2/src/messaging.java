
import java.util.Random;
import java.util.Scanner;

public class messaging {
    public static void startchat() {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\nWelcome to QUick chat");
            System.out.println("Select transaction");
            System.out.println("Option 1 - Select quick chat");
            System.out.println("Option 2 - Send Quick chat");
            System.out.println("Option 3 - Quit");
            System.out.println("Enter your choice(1, 2 or 3):");
            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("feature cming soon");
                    break;

                case 2:

                    scanner.nextLine(); // clear buffer

                    boolean sendingMessages = true;

                    while (sendingMessages) {

                        System.out.print("\n==== SEND a message ====");
                        System.out.print("Enter recipient number: ");
                        String recipient = scanner.nextLine();

                        System.out.print("Enter your message:");
                        String message = scanner.nextLine();

                        String messageId = generateMessageId();

                        System.out.println("Message sent succeessful");
                        System.out.println("message ID : " + messageId);
                        System.out.println("Recipient number= " + recipient);
                        System.out.println("Message : " + message);

                        System.out.println("Do you want to:");
                        System.out.println("1 - Send another message");
                        System.out.println("2 - Quit");
                        System.out.print("Enter your choice");

                        int nextCoice = scanner.nextInt();
                        scanner.nextLine(); // clear the buffer

                        if (nextChoice == 2) {

                            System.out.println("Returning to main menu.");
                            sendMessages = false;

                        } else if (nextCoice != 1) {

                            System.out.println("Invalied option. Go back to the Menu.");
                            sendingMessages = false;
                        }
                    }

                    break;

                case 3
                    ;
                    System.out.println("Bye");
                    return;

                default:
                    System.out.println("Wrong choice. You can only enter 1, 2 or 3");
            }
        }
    }

    private static String generateMessageId() {
        Random random = new Random();
        StringBuilder id = new StringBuilder();
        for (int i = 0; 1 < 5; i++) {
            id.append(random.nextInt(5));
        }
        return id.toString();
    }
}

