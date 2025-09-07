package main.java.unit02.activities;

public class Ship {
    
    //define ship variables
    private String name;
    private int shieldAmount;
    private int hullAmount;

    //define minimum shield and hull amounts using constants
    public static final int MIN_SHIELD = 100;
    public static final int MIN_HULL = 500;

    public Ship(String name,int shieldAmount ,int hullAmount){
        /**
         * first constructor for ship
         * 
         * @param name of ship
         * @param shield amount of ship
         * @param hull amount of ship
         * 
         * @return name of ship
         * @return shield amount of ship
         * @return hull amount of ship
         */
        this.name = name;
        this.shieldAmount = shieldAmount;
        this.hullAmount = hullAmount;
    }

    public Ship(String name){
        /**
         * second constructor for ship
         * 
         * @param name of ship
         * 
         * @return name of ship
         */
        this(name, MIN_SHIELD, MIN_HULL);
    }

    public String getName(){
        /**
         * @param name of ship
         * 
         * @return name of ship
         */
        return this.name;
    }

    public int getShieldAmount(){
        /**
         * @param shield amount of ship
         * 
         * @return shield amount of ship
         */
        return this.shieldAmount;
    }

    public int getHullAmount(){
        /**
         * @param hull amount of ship
         * 
         * @return hull amount of ship
         */
        return this.hullAmount;
    }

}
