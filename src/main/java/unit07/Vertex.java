package main.java.unit07;

import java.util.Set;

public class Vertex<E> {
    private E value;
    private Set<Vertex<E>> neighbors;

    public Vertex(E value, Set<Vertex<E>> neighbors) 
    {
        this.value = value;
        this.neighbors = neighbors;
    }

    public Vertex(E value) 
    {
        this.value = value;
    }

    public E getValue() {
        return this.value;
    }

    public void connect(Vertex<E> neighbor)
    {
        this.neighbors.add(neighbor);
    }

    public boolean connected(Vertex<E> neighbor)
    {
        return this.neighbors.contains(neighbor);
    }

    public Set<Vertex<E>> getNeighbors()
    {
        return this.neighbors;
    }
}
