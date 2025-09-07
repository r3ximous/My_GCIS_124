package main.java.unit03;
import main.java.unit03.Damage.DamageType;

public abstract class Goat {
    private String name;
    protected int maxHP;
    protected int currentHP;

    protected DamageType resistance;
    protected DamageType weakness;

    public Goat(String name, int maxHP, int currentHP, DamageType resistance, DamageType weakness) 
    {
        this.name = name;
        this.maxHP = maxHP;
        this.currentHP = currentHP;
        this.resistance = resistance;
        this.weakness = weakness;
    }

    @Override
    public String toString() 
    {
        return "A goat named "+ this.name + " has " + this.currentHP+ "/"+ this.maxHP + " HP";
    }

    public void heal(int heal_amount)
    {
        if (this.currentHP <= (this.maxHP - heal_amount))
        {
            this.currentHP += heal_amount;
        }
        else
        {
            this.currentHP = this.maxHP;
        }
    }

    public boolean isConcious(){
        if (this.currentHP > 0)
        {
            return true;
        }
        else
        {
            return false;
        }
    }

    public String getName()
    {
        return this.name;
    }

    public int getCurrentHP()
    {
        return this.currentHP;
    }

    public double getHPPercentage()
    {
        double ratio = (double) this.currentHP / this.maxHP;
        int percentage = (int) (ratio * 100);
        return percentage;
    }

    public abstract Attack attack();

    /* 
     * Calculate the damage taken by the goat
     * 
     * @param attack
     */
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
    
}
