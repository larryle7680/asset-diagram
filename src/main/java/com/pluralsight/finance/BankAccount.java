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
    public double deposit(){
        return 0;
    }

    public double withdraw(){
        return 0;
    }


    //Override method
    @Override
    public void getValue() {

    }
}
