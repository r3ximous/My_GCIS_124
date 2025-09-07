package main.java.unit07;

import java.util.Map;
import java.util.LinkedList;
import java.util.HashSet;
import java.util.HashMap;

public class AdjacencyGraph<E> implements Graph<E>{
    
    private Map<E, Vertex<E>> vertices;

    public AdjacencyGraph(Map<E, Vertex<E>> vertices) {
        this.vertices = vertices;
    }

    public AdjacencyGraph() {
        this.vertices = new HashMap<E, Vertex<E>>();
    }

    public void add(E value) 
    {
        this.vertices.put(value, new Vertex<E>(value));
    }

    public boolean contains(E value) 
    {
        return this.vertices.containsKey(value);
    }

    public int size() 
    {
        return this.vertices.size();
    }

    public void connectDirected(E a, E b) 
    {
        this.vertices.get(a).connect(this.vertices.get(b));
    }

    public void connectUndirected(E a, E b) 
    {
        this.vertices.get(a).connect(this.vertices.get(b));
        this.vertices.get(b).connect(this.vertices.get(a));
    }

    public boolean connected(E a, E b) 
    {
        return this.vertices.get(a).connected(this.vertices.get(b));
    }

    @Override
    public boolean bfSearch(E start, E end) throws UnsupportedOperationException 
    {
        LinkedList<E> queue = new LinkedList<E>();
        HashSet<E> visited = new HashSet<E>();
        
        queue.add(start);
        visited.add(start);
        
        while (!queue.isEmpty()) 
        {
            //dequeues the next vertex and call it V
            E V = queue.poll();

            if (V == end) 
            {
                return true;
            }
            else 
            {
                for (E e : visited) 
                {
                    if (!visited.contains(e)) 
                    {
                        visited.add(e);
                        queue.add(e);
                    }
                }
            }
        }
        return false;
    }
}
