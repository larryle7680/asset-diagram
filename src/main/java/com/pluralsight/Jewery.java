package com.pluralsight;

public class Jewery extends FixedAsset {

    //Attributes
    private double karats;

    //Constructor
    public Jewery(String name, double marketValue, double karats) {
        super(name, marketValue);
        this.karats = karats;
    }

    //Override method
    @Override
    public double getValue() {
        return super.getValue();

    }
}
