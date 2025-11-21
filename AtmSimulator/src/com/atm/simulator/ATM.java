package com.atm.simulator;

import java.util.InputMismatchException;
import java.util.Scanner;

public class ATM {
    private Bank bank;
    private Scanner scanner;
    private Account currentAccount = null;

    public ATM() {
        this.bank = new Bank();
        this.scanner = new Scanner(System.in);
    }

    public void run() {
        System.out.println("Welcome to the Core Java ATM Simulator!");

        // Main loop for login
        while (currentAccount == null) {
            login();
            if (currentAccount == null) {
                System.out.println("Authentication failed. Please try again.");
            }
        }

        // Main loop for transactions
        boolean running = true;
        while (running) {
            displayMenu();
            try {
                int choice = scanner.nextInt();
                scanner.nextLine(); // Consume newline

                switch (choice) {
                    case 1:
                        checkBalance();
                        break;
                    case 2:
                        deposit();
                        break;
                    case 3:
                        withdraw();
                        break;
                    case 4:
                        running = false;
                        break;
                    default:
                        System.out.println("Invalid choice. Please select 1-4.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.nextLine(); // Clear the invalid input
            }
        }

        System.out.println("Thank you for using the ATM. Data is being saved...");
        bank.saveAccounts(); // Save data before exit
    }

    private void login() {
        System.out.println("\n--- LOGIN ---");
        System.out.print("Enter Account Number: ");
        String accNum = scanner.nextLine();

        int pin = 0;
        System.out.print("Enter PIN: ");
        try {
            pin = scanner.nextInt();
            scanner.nextLine(); // Consume newline
        } catch (InputMismatchException e) {
            // Do nothing, will fail authentication
            scanner.nextLine();
        }

        currentAccount = bank.authenticate(accNum, pin);
    }

    private void displayMenu() {
        System.out.println("\n--- MAIN MENU (Account: " + currentAccount.getAccountNumber() + ") ---");
        System.out.println("1. Check Balance");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");
        System.out.println("4. Exit");
        System.out.print("Enter choice: ");
    }

    private void checkBalance() {
        double balance = bank.getAccountBalance(currentAccount);
        System.out.printf("\nYour current balance is: $%.2f%n", balance);
    }

    private void deposit() {
        System.out.print("Enter amount to deposit: ");
        try {
            double amount = scanner.nextDouble();
            scanner.nextLine();
            bank.performDeposit(currentAccount, amount);
            System.out.printf("Successfully deposited $%.2f. New balance: $%.2f%n", amount, currentAccount.getBalance());
        } catch (InputMismatchException e) {
            System.out.println("Invalid amount entered.");
            scanner.nextLine();
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void withdraw() {
        System.out.print("Enter amount to withdraw: ");
        try {
            double amount = scanner.nextDouble();
            scanner.nextLine();
            bank.performWithdrawal(currentAccount, amount);
            System.out.printf("Successfully withdrew $%.2f. New balance: $%.2f%n", amount, currentAccount.getBalance());
        } catch (InputMismatchException e) {
            System.out.println("Invalid amount entered.");
            scanner.nextLine();
        } catch (InsufficientFundsException | IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        ATM atm = new ATM();
        atm.run();
    }
}