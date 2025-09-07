package main.java.unit02.activities;
import main.java.unit02.activities.DamageType.WeaponType;

public class Main_battle {

    //main method
    public static void main(String[] args){

                WeaponType weaponType = WeaponType.NORMAL;
                System.out.println(weaponType.toString());

                // prints out the ships in the ship_storage array
                System.out.println("\nShips:");
                for (Ship ship : ship_storage()){
                    System.out.println(ship.getName() + " has " + ship.getShieldAmount() + " shield and " + ship.getHullAmount() + " hull.");
                }
                
                // prints out the weapons in the weapon_storage array
                System.out.println("\nWeapons:");
                for(Weapon weapon : weapon_storage()){
                    System.out.println(weapon.getName() + " does " + weapon.getDamage() + " damage.");
                }

    }

    //define ship variables
    public static Ship[] ship_storage(){
        //define ships
        Ship XWing = new Ship("X-Wing");
        Ship TIEFighter = new Ship("TIE Fighter");
        Ship MelliniumFalcon = new Ship("Mellinium Falcon",500 ,1000);
        Ship imperialShip = new Ship("Imperial Ship",2000 ,2000);
        Ship StarDestroyer = new Ship("Star Destroyer", 500,2500);
        
        Ship X43A = new Ship("X-43A");

        Ship[] ships = {XWing, TIEFighter, MelliniumFalcon, imperialShip, StarDestroyer, X43A};

        return ships;
    }

    //define weapon variables
    public static Weapon[] weapon_storage(){
        //define weapons
        Weapon Lightsaber = new Weapon("Lightsaber", 1000);
        Weapon Crossbow = new Weapon("Crossbow", 500);
        Weapon DarkSaber = new Weapon("Dark Saber", 1500);
        Weapon Blaster = new Weapon("Blaster", 1000);
        Weapon Ak47 = new Weapon("AK-47", 500);
        Weapon M4 = new Weapon("M4", 1000);
        Weapon Sniper = new Weapon("Sniper", 1500);

        Weapon[] weapons = {Lightsaber, Crossbow, DarkSaber, Blaster, Ak47, M4, Sniper};

        return weapons;
    }

}
