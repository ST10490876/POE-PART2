public class Main {

    public static void main(String[]) {
        String[] userData = Registration.register();
        if (userData != null) {
            LoginSystem.login(userData[0], userData[1]);
        }
    }

    }