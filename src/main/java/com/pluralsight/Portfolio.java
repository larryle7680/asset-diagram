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
    }

}
