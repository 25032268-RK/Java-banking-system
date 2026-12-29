/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.atmsystem.task1;

/**
 *
 * @author rebec
 */
import java.time.LocalDateTime;
import java.util.Scanner;
public class ATM {
      private Scanner input = new Scanner(System.in);
      private BankAccount account;
      //The use of this constructor is to receive(= account into the variable account of the ATM object) t
      //he existing BankAccount and store it in the ATM
     // object so that the ATM can access and use the customers account info and methods
    public ATM(BankAccount account) {
    this.account = account;
}  
    public boolean login() {

    int attempts = 0;

    while (attempts < 3) {

        System.out.print("Enter your PIN: ");
        int enteredPin = input.nextInt();

        if (account.verifyPin(enteredPin)) {
            System.out.println("Login successful!");
            return true;
        } else {
            attempts++;
            System.out.println("Incorrect PIN. Try again.");
        }
    }

    System.out.println("Account locked. Too many incorrect attempts.");
    return false;
}
    public void showMenu() {

    int choice;

    do {
        System.out.println("\n===== WELCOME TO FNB BANK =====");
        System.out.println("1. Check Balance");
        System.out.println("2. Deposit Money");
        System.out.println("3. Withdraw Money");
        System.out.println("4. Change PIN");
        System.out.println("5.Show transaction history");
        System.out.println("6. Exit");

        //System.out.print("Enter your choice: ");
       // choice = input.nextInt();
        System.out.print("Enter your choice: ");
//If customer eneters 1 java enters the if statement
//the else runs if the customers enters a letter or something invalid like a decimal
        if (input.hasNextInt()) {
            choice = input.nextInt();
        } else {
            System.out.println("Invalid input! Enter a number.");
            input.next(); //removes/clears the choice variable from the invalid value
            choice = 0;
//by assigning 0, we ensure the default runs(HENCE THE TWO STATEMENTS), so that
//java doesnt reuse the previous menu selection when they enter invalid input
        }
       
        switch (choice) {

            case 1:
                checkBalance();
                break;

            case 2:
                depositMoney();
                break;

            case 3:
                withdrawMoney();
                break;

            case 4:
                changeCustomerPin();
                break;
            case 5:
                showTransactionHistory();
                break;
            case 6:
                System.out.println("Thank you for banking with !");
                break;

            default:
                System.out.println("Invalid choice. Try again.");
        }

    } while (choice != 6);
}
    
    public void checkBalance() {
    System.out.println("Customer: " + account.getName());
    System.out.println("Account Number: " + maskAccountNumber());
    System.out.println("Your current balance is: R" + account.getBalance());
    
    }
    public void depositMoney() {

    //System.out.print("Enter amount to deposit: R");
    //double amount = input.nextDouble(); //amount to be deposited
     System.out.print("Enter amount to deposit: R");
       
    if (input.hasNextDouble()) {
         double amount = input.nextDouble();

        if (account.deposit(amount)) {
            System.out.println("Deposit successful!");
            System.out.println("New balance: R" + account.getBalance());
           printReceipt("Deposit", amount);
        } else {
            System.out.println("Invalid deposit amount.");
        }

    } else {
        System.out.println("Please enter a valid number.");
        input.next();
    }

  
    
}
    public void withdrawMoney() {

    System.out.print("Enter amount to withdraw: R");
   
      
    if (input.hasNextDouble()) {
       double amount = input.nextDouble();

        if (account.withdraw(amount)) {
            System.out.println("Withdrawal successful!");
            System.out.println("Remaining balance: R" + account.getBalance());
           printReceipt("Withdrawal", amount);
        } else {
            System.out.println("Invalid amount or insufficient funds.");
        }

    } else {
        System.out.println("Please enter a valid number.");
        input.next();
    }

    
}
    public void showTransactionHistory() {

    if (account.getTransactions().isEmpty()) {
        System.out.println("No transactions yet.");
        return;
    }

    System.out.println("\n===== TRANSACTION HISTORY =====");

    for (Transaction transaction : account.getTransactions()) { //for each loop

        System.out.println("Type: " + transaction.getType());
        System.out.println("Amount: R" + transaction.getAmount());
        System.out.println("Date: " + transaction.getDate());

        System.out.println("-------------------------");
    }
}
    
    public void changeCustomerPin() {

    System.out.print("Enter your current PIN: ");
    int currentPin = input.nextInt();

    System.out.print("Enter your new PIN: ");
    int newPin = input.nextInt();

    if (account.changePin(currentPin, newPin)) {
        System.out.println("PIN changed successfully!");
    } else {
        System.out.println("Incorrect current PIN or invalid new PIN.");
    }
}
    public String maskAccountNumber() {
    String accountNumber = account.getNumber();

    if (accountNumber == null || accountNumber.length() < 5) {
        return "Invalid account number";
    }

    return "*******" + accountNumber.substring(accountNumber.length() - 3);
}
    
    public void printReceipt(String transactionType, double amount) {

    System.out.println("\n========== TRANSACTION RECEIPT ==========");
    System.out.println("Customer: " + account.getName());
    System.out.println("Account Number: " + maskAccountNumber());
    System.out.println("Transaction: " + transactionType);
    System.out.println("Amount: R" + amount);
    System.out.println("Balance: R" + account.getBalance());
    System.out.println("Date: " + LocalDateTime.now());
    System.out.println("=========================================");
}
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
}
