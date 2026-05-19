package com.pluralsight.finance;
import com.pluralsight.Valuable;

public class CreditCard implements Valuable {

    //Attributes
    private String name;
    private String accountNumber;
    private double balance;

    //Constructor
    public CreditCard(String name, String accountNumber, double balance) {
        this.name = name;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    //Methods for BankAccount
    public double charge(){
        return 0;
    }

    public double pay(){
        return 0;
    }


    //Override method
    @Override
    public void getValue() {

    }


}
