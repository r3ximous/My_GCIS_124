package main.java.unit03;


public class GoatArena {
    
    public static void battle(Goat f, Goat m)
    {
        while(f.isConcious() && m.isConcious())
        {
            m.takeDamage(f.attack());
            System.out.println("\nAfter attack: "+ m);
            f.takeDamage(m.attack());
            System.out.println("After attack: "+ f);
        }

        if(!f.isConcious())
        {
            System.out.println("\n"+m.getName()+ " wins!");
        }
        else if (!m.isConcious())
        {
            System.out.println("\n"+f.getName()+ " wins!");
        }
        else
        {
            System.out.println("\nIt's a draw!");
        }
    }
}
