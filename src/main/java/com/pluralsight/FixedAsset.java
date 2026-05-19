package com.pluralsight;

public abstract class FixedAsset implements Valuable {
    //Attributes
    private String name;
    private double marketValue;

    //Constructor
    public FixedAsset(String name, double marketValue) {
        this.name = name;
        this.marketValue = marketValue;
    }

    @Override
    public void getValue() {

    }
}
