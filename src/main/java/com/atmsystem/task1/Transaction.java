/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.atmsystem.task1;

/**
 *
 * @author rebec
 */
public class Transaction {

    private String transactionType;
    private double amount;
    private String date;

   public Transaction(String transactionType, double amount, String date) {
       this.transactionType = transactionType;
       this.amount = amount;
       this.date = date;
   }
    public String getType(){
       return transactionType; 
    }
    public double getAmount(){
        return amount;
    }
    public String getDate(){
        return date;
    }
    public void setType(String transactionType) {
    this.transactionType = transactionType;
    }
    public void setAmount(double amount){
        this.amount = amount;
    }  
    public void setDate(String date){
        this.date = date;
    }
        
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
}
