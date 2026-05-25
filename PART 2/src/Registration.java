import java.util.Scanner;

public class Registration {

    static Scanner input = new Scanner(System.in);

    public static String[] register() {
        System.out.println("\n==================");
        System.out.println(" Registration ");
        System.out.println(" ==================");

        while (true) {
            System.out.print("Choosea username (max 5 chars, must include '-'): ");
            String username =input.nextLine();

            System.out.print("Choose a password (min 8 chars): ");
            String phone = input.nextLine();

            if (Password.checkUsername(username) && Password.checkPassword(password) && Password.checkPassword(phone)) {
                System.out.println("\nRegisteration successful! Welcome abroad.");
                return new String[]{username,password};
            } else {
                System.out.println("\nRegistration faied. Please try again.");
                return null;
            }
        }
    }

}
