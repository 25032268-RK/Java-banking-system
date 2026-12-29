/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.atmsystem.task1;

/**
 *
 * @author rebec
 */
import java.util.ArrayList;
import java.time.LocalDateTime;
public class BankAccount {
     private String nameCustomer;
     private double balance;
     private int pin;
     private String accountNumber;
    public BankAccount (String nameCustomer, double balance, int pin,String accountNumber){
        this.nameCustomer = nameCustomer;
        this.balance = balance;
        this.pin = pin;
        this.accountNumber = accountNumber;
    } //this is a constructor(method) that automatically runs when you crete an object
   private ArrayList<Transaction> transactions = new ArrayList<>();
    //Getters
    public String getName(){
        return nameCustomer;
    }
    public double getBalance(){
        return balance;
    }
    public int getPin(){
        return pin;
    }
    public String getNumber(){
        return accountNumber;
    }
    //Setters
    public void setName(String nameCustomer){
        this.nameCustomer = nameCustomer;
    }
    public void setBalance(double balance){
        this.balance = balance;
    }
    public void setPin(int pin){
        this.pin = pin;
    }
    public void setNumber(String accountNumber){
        this.accountNumber = accountNumber;
    }
    public boolean verifyPin(int enteredPin) {
    return pin == enteredPin;
}

    public boolean deposit(double amount) {
    if (amount <= 0) {
        return false;
    }

    balance += amount;
    transactions.add(new Transaction(
        "Deposit",
        amount,
        LocalDateTime.now().toString()
    ));
    
    return true;
}

    public boolean withdraw(double amount) {
    if (amount <= 0 || amount > balance) {
        return false;
    }

    balance -= amount;
    transactions.add(new Transaction(
        "Withdrawal",
        amount,
        LocalDateTime.now().toString()
      ));
    return true;
    }
    public ArrayList<Transaction> getTransactions() {
    return transactions;
    } 
    
    public boolean changePin(int currentPin, int newPin) {

    if (pin != currentPin) {
        return false;
    }

    if (newPin < 1000 || newPin > 9999) {
        return false;
    }

    pin = newPin;
    return true;
}
    
    
    
    
    
    
    
}
