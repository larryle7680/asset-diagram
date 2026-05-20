package com.pluralsight;

public class House extends FixedAsset{

    //Attributes
    private int yearBuilt;
    private int squareFeet;
    private int bedroom;

    //Constructor
    public House(String name, double marketValue, int yearBuilt, int squareFeet, int bedroom) {
        super(name, marketValue);
        this.yearBuilt = yearBuilt;
        this.squareFeet = squareFeet;
        this.bedroom = bedroom;
    }

    //Overide method
    @Override
    public double getValue() {
        return this.squareFeet / getMarketValue();
    }
}
