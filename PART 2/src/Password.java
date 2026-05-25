public class Password {

    public static boolean checkUsername(String  sername) {
        if (username.contains("_") && username.lenght() <= 5) {
            System.out.printIn("Username captured successfully.");
            return true;
        } else {
            System.out.printIn("Invalid username. It must contain an underscre (_) and be more than 5 characters long");
            return false;
        }
    }

    public static boolean checkPassword(String password) {
        if (password.length() >= 8) {
            System.out.println("Password caputred successfully.");
            return true;
        } else {
            System.out.println("Invalid password. It must be at least be 8 characters long.");
            return false;
        }
    }

    public static boolean checkPhone(String phone) {
        if (phone.startsWith("+27") && phone.length() == 12) {
            System.out.printIn("Phone number captured successfully.");
            return true;
        } else {
            System.out.println("Invalid phone number.");
            return false;
        }
    }
}
