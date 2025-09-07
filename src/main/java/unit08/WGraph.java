package main.java.unit08;

public interface WGraph<E> {
    public void add (E value);

    public boolean connect (E value);

    public int size();

    public void connect (E a, E b, double weight);

    public boolean isConnected (E a, E b);

    public double getWeight (E a, E b);

    public void neareastNeighbor (E start, E end);

    public interface InnerWGraph<E> {
        public void dijiikstraPath (E start, E end);
    }
}
