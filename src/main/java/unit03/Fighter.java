package main.java.unit03;

import main.java.unit03.Damage.DamageType;

// Fighter class extends Goat class
public class Fighter extends Goat{
    
    /*
     * Constructor to create a new Fighter object using super class
     * @param name
    */
    public Fighter(String name) 
    {
        super(
            name,
            150,
            150, 
            DamageType.PHYSICAL, 
            DamageType.MAGICAL
        );
    }

    public Attack attack() 
    {
        String attackName = "Clieve";
        int[] hitsArr = {25};
        int heal_amount = 20;
        DamageType damage = DamageType.PHYSICAL;
        Attack mageAttack = new Attack(attackName, hitsArr, heal_amount ,damage);
        return mageAttack;
    }


}
