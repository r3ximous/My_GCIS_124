package main.java.unit03;

public class Final_Goat extends GoatArena{
    public static void main(String[] args) 
    { 
        /* 
        Fighter first = new Fighter("Tifa");
        Fighter second = new Fighter("Cloud");
        Mage firstMage = new Mage("Gandalf");
        Mage secondMage = new Mage("Morty");

        System.out.println(first);
        System.out.println(second);
        System.out.println(firstMage);
        System.out.println(secondMage);

        first.takeDamage(second.attack());
        second.takeDamage(first.attack());
        firstMage.takeDamage(secondMage.attack());
        secondMage.takeDamage(firstMage.attack());
        System.out.println("\n The goats attack eachother \n");

        System.out.println(first);
        System.out.println(second);
        System.out.println(firstMage);
        System.out.println(secondMage);
        */
        
        Mage1 goat1 = new Mage1("Gilgamaesh");
        Fighter goat2 = new Fighter("Sephiroth");

        System.out.println(goat1);
        System.out.println(goat2);

        battle(goat2, goat1);


        Goat g = new Mage1("Gandalf");
        Goat h = new Fighter("Tifa");

        System.out.println("\n \n"+g);
        System.out.println(h);

        battle(h, g);
    }
}
