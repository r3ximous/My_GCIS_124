package main.java.unit03;
import main.java.unit03.Damage.DamageType;

public class Thief extends Goat{
    public Thief(String name) 
    {
        super(
            name,
            100,
            100, 
            DamageType.PHYSICAL, 
            DamageType.MAGICAL
        );
    }

    public Attack attack() 
    {
        String attackName = "Stability - Stab";
        //create an array of hits
        int[] hitsArr = {20,20,20};
        int heal_amount = 40;
        DamageType damage = DamageType.POISON;
        Attack thiefAttack = new Attack(attackName, hitsArr, heal_amount ,damage);
        return thiefAttack;
    }

    
}
