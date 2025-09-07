package main.java.unit02.activities;

public class DamageType {
    
    //define weapon types using enumerate
    public enum WeaponType {
        //define weapon types
        NORMAL ("Normal", 2),
        HEAVY ("Heavy",3),
        ION ("Ion",1);
    
        // weapon type variable
        private String damageType;
        private int damageValue;
    
        //constructor
        private WeaponType(String damage, int value){
            this.damageType = damage;
            this.damageValue = value;
        }
    
        @Override
        public String toString(){
            return damageType + " " + damageValue;
        }
    }
}

