/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package regforassignment;

/**
 *
 * @author RC_Student_lab
 */


import java.util.Scanner;

import java.util.Scanner;

public class Regforassignment {

    public void userInput() {
        String name;
        String surname;
        String username;
        String password;
        String cellphone_number;

        Scanner scan = new Scanner(System.in);

        // Prompt user to enter name
        System.out.println("Hi, please enter your name:");
        name = scan.nextLine();

        // Prompt user to enter surname
        System.out.println("Hi, please enter your surname:");
        surname = scan.nextLine();

        // Prompt user to enter username
        do {
            System.out.println("Hi, please enter your username:");
            username = scan.nextLine();
        } while (!checkUsername(username));

        // Prompt user to enter password
        do {
            System.out.println("Hi, please enter your password:");
            password = scan.nextLine();
        } while (!checkPassword(password));

        // Prompt user to enter cellphone number
        do {
            System.out.println("Enter phone number with +27 and 9 digits (e.g., +27812345678):");
            cellphone_number = scan.nextLine();
        } while (!checkPhoneNumber(cellphone_number));

        System.out.println("Registration completed successfully!");
    }

    public boolean checkUsername(String username) {
        if (username.contains("_") && username.length() <= 5) {
            System.out.println("Username is successfully captured");
            return true;
        } else {
            System.out.println("Your username does not meet the conditions: include an underscore and be at most 5 characters.");
            return false;
        }
    }

    public boolean checkPassword(String password) {
        boolean hasMinLength = password.length() >= 8;
        boolean hasUppercase = password.matches(".*[A-Z].*");
        boolean hasDigit = password.matches(".*\\d.*");
        boolean hasSpecialCharacter = password.matches(".*[!@#$%^&*()\\-_=+{}\\[\\]:;\"'<>,.?/\\\\|].*");

        if (hasMinLength && hasDigit && hasUppercase && hasSpecialCharacter) {
            System.out.println("Password is successfully captured");
            return true;
        } else {
            System.out.println("Your password does not meet the following conditions:");
            System.out.println("- At least 8 characters");
            System.out.println("- At least one uppercase letter");
            System.out.println("- At least one digit");
            System.out.println("- At least one special character");
            return false;
        }
    }

    public boolean checkPhoneNumber(String phoneNumber) {
        boolean startsWithPlus27 = phoneNumber.startsWith("+27");
        boolean hasCorrectLength = phoneNumber.length() == 12;
        boolean isAllDigits = phoneNumber.substring(3).matches("\\d{9}");

        if (startsWithPlus27 && hasCorrectLength && isAllDigits) {
            System.out.println("CellPhone number has been successfully captured");
            return true;
        } else {
            System.out.println("Phone number did not meet the requirement. It must start with +27 and be followed by 9 digits.");
            return false;
        }
    }
}