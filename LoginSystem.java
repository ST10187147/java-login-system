import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Enter Username:");
        String username = input.nextLine();

        System.out.println("Enter Password:");
        String password = input.nextLine();

        if (isValidLogin(username, password)) {
            System.out.println("Login successful. Welcome!");
        } else {
            System.out.println("ERROR: Invalid username or password.");
        }

        input.close();
    }

    private static boolean isValidLogin(String username, String password) {

        String correctUsername = "admin_1";
        String correctPassword = "Pass@437";

        return username.equals(correctUsername) && password.equals(correctPassword);
    }
}
