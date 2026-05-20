package com.pluralsight;

public class Gold extends FixedAsset{

    //Attributes
    private double weight;

    //Constructor
    public Gold(String name, double marketValue, double weight) {
        super(name, marketValue);
        this.weight = weight;
    }

    @Override
    public double getValue() {
      return  super.getValue();
    }
}
