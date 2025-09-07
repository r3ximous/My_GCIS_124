package main.java.unit03;

import main.java.unit03.Damage.DamageType;;

/**
 * Attack object defines...
 */
public class Attack {

    public static final int HEAL_MIN = 5;
    public static final int[] HIT_MIN = { 0 };

    private String name;
    private int[] hits;
    private int heal_amount;
    private DamageType damageTypes;

    /**
     * Constructor to create a new attack object
     * @param name
     * @param hits
     * @param heal_amount
     * @param damageTypes
     */
    public Attack(String name, int[] hits, int heal_amount ,DamageType damageTypes) {
        this.name = name;
        this.hits = hits;
        this.heal_amount = heal_amount;
        this.damageTypes = damageTypes;
    }

    /**
     * Constructor to create a new attack object
     * @param name
     * @param damageTypes
     */
    public Attack(String name, DamageType damageTypes) {
        this(name, HIT_MIN, HEAL_MIN, damageTypes);
    }

    /**
     * Get the name of the attack
     * @return name
     */
    public String getName() {
        return name;
    }

    /**
     * Get the number of hits of the attack
     * @return number of hits
     */
    public int getHits() {
        return hits.length;
    }

    /**
     * Get the heal amount of the attack
     * @return heal amount
     */
    public int getHealAmount() {
        return heal_amount;
    }

    /**
     * Get the damage types for the attack
     * @return damage type
     */
    public DamageType getDamageType() {
        return damageTypes;
    }

    /**
     * Get the total damage of the attack
     * @return total damage
     */
    public int getTotalDamage() {
        int totalDamage = 0;
        for (int hit : hits) {
            totalDamage += hit;
        }
        return totalDamage;
    }

    /**
     * adds 25% of the attack to the total damage for weaknesses
     * @param sumAttack
     * @return calculatedAttack
     */
    public int weakness_calc(int sumAttack) {
        int calculatedAttack = 0;
        int quaterAttack = sumAttack / 4;

        calculatedAttack = sumAttack + quaterAttack;
        return calculatedAttack;
    }

    /**
     * subtracts 25% of the attack to the total damage for resistances
     * @param sumAttack
     * @return calculatedAttack
     */
    public int resistance_calc(int sumAttack) {
        int calculatedAttack = 0;
        int quaterAttack = sumAttack / 4;

        calculatedAttack = sumAttack - quaterAttack;
        return calculatedAttack;
    }

    /**
     * calculates the total damage of the attack based on type mathcup
     * @param resistance
     * @param weakness
     * @return calculatedAttack
     */
    public int Type_Matchup(DamageType resistance, DamageType weakness) {
        // calculate the total damage from the array of attack values
        int sumAttack = getTotalDamage();

        int calculatedAttack = 0;

        // if the attack is resistant, subtract 25% to the attack
        if(getDamageType().equals(resistance))
        {
            calculatedAttack =resistance_calc(sumAttack);
        }
        // if attack is a weakness, add 25% to the attack
        else if(getDamageType().equals(weakness))
        {
            calculatedAttack = weakness_calc(sumAttack);
        }
        else{
            calculatedAttack = sumAttack;
        }

        return calculatedAttack;
    }
}
