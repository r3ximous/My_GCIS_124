package main.java.unit05;

public class Node<N> {

    private N value;
    private Node<N> next;

    public Node(N value, Node<N> next) 
    {
        this.value = value;
        this.next = next;
    }

    public Node(N value) 
    {
        this.value = value;
        this.next = null;
    }

    public N getValue() {return value;}

    public Node<N> getNext() {return next;}

    public void setNext(Node<N> nextNode) {this.next = nextNode;}

    public String toString() 
    {
        return String.valueOf(this.value);
    }
}
