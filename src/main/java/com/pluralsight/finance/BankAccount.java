package com.pluralsight.finance;
import com.pluralsight.Valuable;

public class BankAccount implements Valuable {

    //Attributes
    private String name;
    private String accountNumber;
    private double balance;

    //Constructor
    public BankAccount(String name, String accountNumber, double balance) {
        this.name = name;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    //Methods for BankAccount
    public void deposit(double amount){
        this.balance += amount;
    }

    public void withdraw(double amount){
        this.balance -= amount;
    }


    //Override method
    @Override
    public double getValue() {
        return balance;
    }
}
