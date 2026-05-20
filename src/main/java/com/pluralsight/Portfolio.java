package com.pluralsight;

import java.util.ArrayList;

public class Portfolio extends FixedAsset{
    //Attributes
    private String name;
    private String owner;

    //Empty ArrayList
    private ArrayList<Valuable> valuables = new ArrayList<>();

    //Constructor
    public Portfolio(String name, double marketValue, String owner, String name1) {
        super(name, marketValue);
        this.owner = owner;
        this.name = name1;
    }

    //this method will add stuff inside my empty ArrayList of valuables.
    public void add (Valuable asset){
        this.valuables.add(asset);
    }

    //getValue to loop through all the stuff in my List and add it all together to get a totalValue
    public double getValue(){
        double totalValue = 0;
        for(Valuable asset : valuables){
        totalValue += asset.getValue();
        }
        return totalValue;
    }

    //getMostValuable method
    public void getMostValuable(){
        //Made my starting point and choosing the first spot in my valuables list
        Valuable mostValuable = valuables.get(0);
        //loop through the ArrayList of valuable
        for(Valuable asset : valuables){
            //Used getValue to actually get the value and compare the stuff inside the list to the item spot I chose
            if(asset.getValue() > mostValuable.getValue()){
                //If this satisfies the condition, store the asset into mostValuable.
                mostValuable = asset;
            }
        }
        System.out.println("The most valuable is: " + mostValuable);
    }

    //getLeastValuable method
    public void getLeastValuable(){
        Valuable leastValuable = valuables.get(0);
        //loop through the ArrayList of valuable
        for(Valuable asset : valuables){
            if(asset.getValue() < leastValuable.getValue()){
                leastValuable = asset;
            }
        }
        System.out.println("The least valuable is: " + leastValuable);
    }

}
