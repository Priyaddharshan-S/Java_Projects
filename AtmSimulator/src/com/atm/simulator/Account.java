package com.atm.simulator;

import java.io.Serializable;

public class Account implements Serializable {
    private static final long serialVersionUID = 1L; // For serialization
    private String accountNumber;
    private int pin;
    private double balance;

    // Constructor
    public Account(String accountNumber, int pin, double initialBalance) {
        this.accountNumber = accountNumber;
        this.pin = pin;
        this.balance = initialBalance;
    }

    // Getters
    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    // Validation
    public boolean validatePin(int enteredPin) {
        return this.pin == enteredPin;
    }

    // Business Logic Methods
    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be positive.");
        }
        this.balance += amount;
    }

    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be positive.");
        }
        if (this.balance < amount) {
            throw new InsufficientFundsException("Insufficient funds. Current balance: $" + this.balance);
        }
        this.balance -= amount;
    }
}

// Custom Exception for robust handling
class InsufficientFundsException extends Exception {
    public InsufficientFundsException(String message) {
        super(message);
    }
}