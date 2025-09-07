package main.java.unit07;

public class Graphs {
    
    public static Graph<String> makeGraph() 
    {
        Graph<String> g = new AdjacencyGraph<String>();

        g.add("A");
        g.add("B");
        g.add("C");
        g.add("D");
        g.add("E");
        g.add("F");
        g.add("G");
        g.add("H");
        
        g.add("I");
        g.add("J");
        g.add("K");

        g.connectUndirected("A", "B");
        g.connectDirected("A", "C");

        g.connectUndirected("B", "E");

        g.connectUndirected("C", "D");
        g.connectUndirected("C", "E");
        g.connectDirected("C", "H");

        g.connectUndirected("D", "F");
        g.connectDirected("D", "B");

        g.connectDirected("E", "F");

        g.connectUndirected("F", "G");

        g.connectUndirected("I", "K");
        g.connectDirected("J","I");
        g.connectUndirected("K","J");

        return g;
    }
}
