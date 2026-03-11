package Cajero;

import java.util.ArrayList;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

    // Atributes
class User {
    String username;
    String password;
    double balance;
    boolean isLocked;
    int loginAttempts;
    ArrayList<String> transactions;

    //Constructors
    public User(String username, String password, double initialBalance) {
        this.username = username;
        this.password = password;
        this.balance = initialBalance;
        this.isLocked = false;
        this.loginAttempts = 0;
        this.transactions = new ArrayList<>();
        addTransaction("Initial Deposit", initialBalance, initialBalance);
    }

    // Methods
    public void addTransaction(String concept, double amount, double resultingBalance) { // Register any transaction with date and hour
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String timestamp = dtf.format(LocalDateTime.now());
        String entry = String.format("%s | %-15s | %-10.2f | %-10.2f",
                timestamp, concept, amount, resultingBalance);
        this.transactions.add(entry);
    }
}