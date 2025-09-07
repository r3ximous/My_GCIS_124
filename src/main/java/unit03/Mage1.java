package main.java.unit03;
import main.java.unit03.Damage.DamageType;

public class Mage1 extends Goat{
    
    public Mage1(String name) 
    {
        super(
            name,
            125,
            125, 
            DamageType.MAGICAL, 
            DamageType.PHYSICAL
        );
    }

    public Attack attack() 
    {
        String attackName = "Magic Missile";
        int[] hitsArr = {9, 9, 9,9};
        int heal_amount = currentHP / 2;
        DamageType damage = DamageType.MAGICAL;
        Attack mageAttack = new Attack(attackName, hitsArr, heal_amount ,damage);
        return mageAttack;
    }

}
