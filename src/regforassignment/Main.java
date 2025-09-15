package regforassignment;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        Regforassignment reg = new Regforassignment();
        Login login = new Login();

        String name, surname, username, password, phone;

        // Collect user details
        System.out.println("Welcome to the Registration System");

        System.out.print("Enter your name: ");
        name = scan.nextLine();

        System.out.print("Enter your surname: ");
        surname = scan.nextLine();

        do {
            System.out.print("Enter username: ");
            username = scan.nextLine();
        } while (!reg.checkUsername(username));

        do {
            System.out.print("Enter password: ");
            password = scan.nextLine();
        } while (!reg.checkPassword(password));

        do {
            System.out.print("Enter phone number (+27 and 9 digits): ");
            phone = scan.nextLine();
        } while (!reg.checkPhoneNumber(phone));

        // Register user
        String registrationMessage = login.registerUser(username, password, phone);
        System.out.println(registrationMessage);

        // Login attempt
        System.out.println("\n--- LOGIN ---");
        System.out.print("Enter username: ");
        String loginUsername = scan.nextLine();

        System.out.print("Enter password: ");
        String loginPassword = scan.nextLine();

        login.loginUser(loginUsername, loginPassword);
        System.out.println(login.returnLoginStatus());

        scan.close();
    }
}
