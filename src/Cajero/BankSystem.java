package Cajero;

import java.util.Scanner;
import java.util.ArrayList;

public class BankSystem {
    static ArrayList<User> userDatabase = new ArrayList<>();
    static Scanner input = new Scanner(System.in);
    static User currentUser = null;

    public static void main(String[] args) {
        mainMenu();
    }

    // Registration and Authentication
    public static void mainMenu() {
        int option;
        do {
            System.out.println("\n--- WELCOME TO MI PLATA BANK ---");
            System.out.println("1. Login");
            System.out.println("2. Register");
            System.out.println("3. Exit");
            System.out.print("Select an option: ");
            option = input.nextInt();
            input.nextLine(); // Clear buffer

            switch (option) { // Option Menu
                case 1 -> login();
                case 2 -> register();
                case 3 -> System.out.println("Thank you for using our services.");
                default -> System.out.println("Invalid option.");
            }
        } while (option != 3 && currentUser == null);
    }

    public static void register() { // Registration
        System.out.println("\n--- USER REGISTRATION ---");
        System.out.print("Enter username: ");
        String name = input.nextLine();
        System.out.print("Enter password: ");
        String pass = input.nextLine();
        System.out.print("Initial balance: ");
        double balance = input.nextDouble();

        userDatabase.add(new User(name, pass, balance));
        System.out.println("Registration successful!");
    }

    public static void login() { // Authentication
        System.out.print("Username: ");
        String name = input.nextLine();

        User user = findUser(name);
        if (user == null) {
            System.out.println("User not found.");
            return;
        }

        if (user.isLocked) { // Locked for wrong password
            System.out.println("Account locked for 24 hours, contact your bank");
            return;
        }

        while (user.loginAttempts < 3) { // Login attempts
            System.out.print("Password (Attempt " + (user.loginAttempts + 1) + "/3): ");
            String pass = input.nextLine();

            if (user.password.equals(pass)) {
                user.loginAttempts = 0; // Reset counter on success login
                currentUser = user;
                System.out.println("Access granted.");
                transactionMenu();
                return;
            } else {
                user.loginAttempts++;
                System.out.println("Incorrect password.");
                if (user.loginAttempts == 3) {
                    user.isLocked = true;
                    System.out.println("Account locked for 24 hours, contact your bank.");
                }
            }
        }
    }

    // Transaction Module
    public static void transactionMenu() {
        int option;
        do {
            System.out.println("\n--- TRANSACTION MENU ---");
            System.out.println("1. Withdraw");
            System.out.println("2. Deposit");
            System.out.println("3. Check Balance");
            System.out.println("4. Transaction History");
            System.out.println("5. Logout");
            System.out.print("Select: ");
            option = input.nextInt();

            switch (option) {
                case 1 -> withdraw();
                case 2 -> deposit();
                case 3 -> System.out.println("Current Balance: $" + currentUser.balance);
                case 4 -> showHistory();
                case 5 -> currentUser = null;
            }
        } while (option != 5);
    }

    public static void withdraw() {
        System.out.print("Amount to withdraw: ");
        double amount = input.nextDouble();
        if (amount > currentUser.balance) {
            System.out.println("Insufficient funds. [cite: 70, 130]");
        } else if (amount <= 0) {
            System.out.println("Invalid amount.");
        } else {
            currentUser.balance -= amount;
            currentUser.addTransaction("Withdrawal", amount, currentUser.balance);
            System.out.println("Withdrawal successful. New balance: $" + currentUser.balance);
        }
    }

    public static void deposit() {
        System.out.print("Amount to deposit: ");
        double amount = input.nextDouble();
        if (amount > 0) {
            currentUser.balance += amount;
            currentUser.addTransaction("Deposit", amount, currentUser.balance);
            System.out.println("Deposit successful. New balance: $" + currentUser.balance);
        } else {
            System.out.println("Amount must be positive.");
        }
    }

    public static void showHistory() {
        System.out.println("\n--- TRANSACTION HISTORY ---");
        System.out.println("Date and Time        | Concept         | Amount     | Balance");
        for (String record : currentUser.transactions) {
            System.out.println(record);
        }
    }

    public static User findUser(String username) {
        for (User u : userDatabase) {
            if (u.username.equalsIgnoreCase(username)) return u;
        }
        return null;
    }
}