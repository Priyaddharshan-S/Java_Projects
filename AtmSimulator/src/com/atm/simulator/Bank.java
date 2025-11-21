package com.atm.simulator;

import java.io.*;
import java.util.HashMap;
import java.util.Map;

public class Bank {
    // HashMap for efficient account lookup (Key: Account Number, Value: Account Object)
    private Map<String, Account> accounts;
    private static final String DATA_FILE = "bank_data.ser";

    public Bank() {
        this.accounts = new HashMap<>();
        loadAccounts(); // Load data when the Bank object is created
    }

    // --- Data Persistence (Serialization) ---
    private void loadAccounts() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(DATA_FILE))) {
            // Unchecked cast is safe here because we know we saved a Map<String, Account>
            this.accounts = (Map<String, Account>) ois.readObject();
            System.out.println("Data loaded successfully.");
        } catch (FileNotFoundException e) {
            System.out.println("No existing data file found. Starting with initial accounts.");
            initializeAccounts();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error loading data: " + e.getMessage());
            initializeAccounts(); // Fallback to initial accounts on error
        }
    }

    public void saveAccounts() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(DATA_FILE))) {
            oos.writeObject(accounts);
            System.out.println("Data saved successfully.");
        } catch (IOException e) {
            System.err.println("Error saving data: " + e.getMessage());
        }
    }

    // --- Initial Account Setup ---
    private void initializeAccounts() {
        // Setup a few initial accounts for testing
        accounts.put("123456", new Account("123456", 1234, 1000.00));
        accounts.put("987654", new Account("987654", 9876, 500.50));
        System.out.println("Initial accounts created.");
    }

    // --- Business Logic ---

    public Account authenticate(String accountNumber, int pin) {
        Account acc = accounts.get(accountNumber);
        if (acc != null && acc.validatePin(pin)) {
            return acc;
        }
        return null; // Authentication failed
    }

    public void performDeposit(Account account, double amount) {
        account.deposit(amount);
    }

    public void performWithdrawal(Account account, double amount) throws InsufficientFundsException {
        account.withdraw(amount);
    }

    public double getAccountBalance(Account account) {
        return account.getBalance();
    }
}
