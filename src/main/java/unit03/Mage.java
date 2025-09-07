package main.java.unit03;
import main.java.unit03.Damage.DamageType;

public class Mage {

    private static final int HP_AMOUNT = 125;

    private String name;
    private int maxHP;
    private int currentHP;

    private DamageType resistance = DamageType.MAGICAL;
    private DamageType weakness = DamageType.PHYSICAL;

    /**
     * Create a new Mage with a name, maxHP, and currentHP
     * @param name
     * @param maxHP
     * @param currentHP
     */
    public Mage(String name, int maxHP, int currentHP) 
    {
        this.name = name;
        this.maxHP = maxHP;
        this.currentHP = currentHP;
    }

    /**
     * This constructor calls the other constructor with the currentHP set to maxHP
     * @param name
     * @param maxHP
     */
    public Mage(String name) 
    {
        this(name, HP_AMOUNT, HP_AMOUNT);
    }

    /**
     * Get the name of the Mage
     * @return name
     */
    public String toString()
    {
        return "A Mage named "+ this.name + " has " + this.currentHP + "/" + this.maxHP + " HP";
    }

    /**
     * Create an attack object for the mage
     * 
     * @return attack stats
     */
    public Attack attack()
    {
        String attackName = "Magic Missile";
        int[] hitsArr = {9, 9, 9, 9};
        int heal_amount = HP_AMOUNT / 2;
        DamageType damage = DamageType.MAGICAL;
        Attack mageAttack = new Attack(attackName, hitsArr, heal_amount ,damage);
        return mageAttack;
    }

    /**
     * Get the current HP of the mage
     * @return current HP
     */
    public boolean isConcious()
    {
        if (this.currentHP > 0)
        {
            return true;
        }
        else
        {
            return false;
        }
    }

    /**
     * calculate the percentage of HP remaining
     * @return percentage of HP remaining 
     */
    public double getHPPercentage()
    {
        double ratio = (double) this.currentHP / this.maxHP;
        int percentage = (int) (ratio * 100);
        return percentage;
    }


    public void takeDamage(Attack attack)
    {
        // calculate the total damage from the array of attack values
        int calculatedAttack = attack.Type_Matchup(resistance, weakness);

        // applies calculated attack to current HP
        if(isConcious() && this.currentHP >= calculatedAttack)
        {
            this.currentHP = this.currentHP - calculatedAttack;
        }
        else
        {
            this.currentHP = 0;
        }
    }

    public void heal(int healAmount)
    {
        if(isConcious() && this.currentHP + healAmount <= this.maxHP)
        {
            this.currentHP += healAmount;
        }
        else
        {
            this.currentHP = this.maxHP;
        }
    }

    public String getName()
    {
        return this.name;
    }
}