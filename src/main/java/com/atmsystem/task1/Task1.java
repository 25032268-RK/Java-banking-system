/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.atmsystem.task1;

/**
 *
 * @author rebec
 */
import java.util.Scanner;
public class Task1 {
    
    
    public static void main(String[] args) {

        BankAccount myAccount = new BankAccount("Becca", 500.88, 1234,"1234567890");

        ATM myATM = new ATM(myAccount);

        if (myATM.login()) {
            myATM.showMenu();
        }
    }

     /* static Scanner input = new Scanner(System.in);
       String nameCustomer = "Becca";
       double balance = 500.88;
       int pin = 1234;
    public static void main(String[] args) {
        Task1 account = new Task1();
        boolean answer = account.verifyPin();
        if(answer){
          account.menu();
        } else{
            boolean loggedIn = false;  //to track whether the customer logis in successfully
            for(int i=1; i < 3; i++){
                System.out.println("Re-enter your pin: ");
                int retryPin = input.nextInt();
                if(retryPin == account.pin){
                    loggedIn = true;
                    System.out.println("Login successful");
                    //account.menu();
                     break;  //this stops the for loop if the pin is correct then it goes to line 39 to open the menu
                }else{
                    System.out.println("Incorrect PIN. Try again");
                }
                
            }
            
           // System.out.println("Enter the correct pin: ");  
           if(loggedIn){
               account.menu();
           } else{
               System.out.println("Yout account has been locked");
           }
        }
        
       
    }
    public void menu(){
        int choice;
        do{
        System.out.println("=======WELCOME TO FNB BANK=======");
        System.out.println("1.Check Balance");
        System.out.println("2.Deposit Money");
        System.out.println("3.Withdraw Money");
        System.out.println("4.Change PIN");
        System.out.println("5.Exit");
        
        System.out.println("Enter your choice: ");
        choice = input.nextInt();
        
        switch(choice){
            case 1: 
                checkBalance();
                break;
            case 2:
                depositMoney();
                break;
            case 3:
                withdraw();
                break;
            case 4:
                changePin();
                break;
            case 5:
                System.out.println("You have exited");
                break;
            default:
                System.out.println("Invalid option. Please try again");
                break;
        }
        }while(choice != 5);
    }
    public  double withdraw(){
        try{
        System.out.println("Enter  to withdraw: ");
        double amount = input.nextDouble();
        if(balance < amount){
            System.out.println("Insufficient funds");
            return balance;
        } else if(amount <= 0){
            System.out.println("Incorrect amount");
            return balance;
        } else{
            System.out.println("Successful withdraw");
            balance = balance - amount;
            System.out.println("Withdrawal amount: " + amount);
            System.out.println("The balance: " + balance);
            return  balance;
            //System.out.println("Successful withdraw");
        }
        } catch(Exception e){
            System.out.println("Please enter a valid amount");
            input.nextLine();
            return balance;
        }
            
            
    }
    public double checkBalance(){
        System.out.println("The balance is: " + balance);
        return balance;
    }
    public double depositMoney(){
        try{
        System.out.println("Enter the amount to deposit: ");
        double amount = input.nextDouble();
        if(amount <= 0){
            System.out.println("Invalid amount");
            return balance;
        } else{
            balance += amount;
            System.out.println("Deposit succesfully");
            System.out.println("Deposit amount: " + amount);
            System.out.println("The balance: " + balance);
            return balance;
        }
        } catch(Exception e){
            System.out.println("Please enter a valid amount");
            input.nextLine();
            return balance;
        }
            
    }
    public boolean verifyPin(){
        try{
        System.out.println("Enter the PIN: ");
        int enterPin = input.nextInt();
        if(pin == enterPin){
            System.out.println("Login successful");
            return true;
        } else{
            System.out.println("Incorrect PIN.Try Again.");
            return false;
        }
        } catch(java.util.InputMismatchException e){
            System.out.println("Invalid input. Enter numbers only");
            input.nextLine();  //clears inavlid text so it doesn't interfere with the next input
            return false;
        }
    }  
        
    public void changePin(){  
        try{
        System.out.println("Enter your current pin: ");
        int currentPin = input.nextInt();
        if(currentPin == pin){
            System.out.println("Enter a new pin: ");
            int newPin = input.nextInt();
            if (newPin >= 1000 && newPin <= 9999) {
            pin = newPin;
                System.out.println("PIN changed successfully");
        } else {
            System.out.println("Invalid PIN");
           System.out.println("Failed to change your PIN");
           
        }

    } else {
            System.out.println("Incorrect PIN");
            System.out.println("Failed to change your PIN");
    }

        
    }catch(java.util.InputMismatchException e){
     System.out.println("Incorrect value.Please enter numbers only");
    input.nextLine();
}
}
*/
 }
        

