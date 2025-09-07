package main.java.unit02.activities;

public class Weapon {
    //define weapon variables
    private String name;
    private int damage;

    //constructor
    public Weapon(String name, int damage){
        /**
         * first constructor for weapon
         * 
         * @param name of weapon
         * @param damage of weapon
         * 
         * @return name of weapon
         * @return damage of weapon
         */
        this.name = name;
        this.damage = damage;
    }

    //constructor
    public Weapon(String name){
        /**
         * second constructor for weapon
         * 
         * @param name of weapon
         * 
         * @return name of weapon
         */
        this(name, 500);
    }

    public String getName(){
        /**
         * gets name of weapon
         * 
         * @param name of weapon
         * 
         * @return name of weapon
         */
        return this.name;
    }

    public int getDamage(){
        /**
         * gets damage of weapon
         * 
         * @param damage of weapon
         * 
         * @return damage of weapon
         */
        return this.damage;
    }
}
