package main.java.unit03b;

public interface Animal {
    static final String KINGDOM = "Animalia";

    public static String getKingdom() 
    {
        return KINGDOM;
    }

    public abstract void speak();
}
