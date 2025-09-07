package main.java.unit05;

public class NodeQueue<N> implements Queue<N>{
    
    public Node<N> front;
    public Node<N> back;
    public int size;

    public NodeQueue(Node<N> front, Node<N> back, int size) {
        this.front = null;
        this.back = null;
        this.size = 0;
    }

    public NodeQueue() {
        this.front = null;
        this.back = null;
        this.size = 0;
    }

    public Node<N> getFirst() 
    {
        return this.front;
    }

    public Node<N> getLast() 
    {
        return this.back;
    }

    public Boolean isEmpty() 
    {
        return size == 0;
    }

    @Override
    public void enqueue(N nodeName) 
    {
        Node<N> newNode = new Node<>(nodeName);
        if(isEmpty())
        {
            this.front = newNode;
            this.back = newNode;
            size++;
        }
        else
        {
            this.back.setNext(newNode);
            this.back = newNode;
            size++;
        }
    }

    @Override
    public N dequeue() {
        if (this.front == null) {
            return null;
        }

        Node<N> temp = this.front;
        this.front = this.front.getNext();
        size--;

        if (this.front == null) {
            this.back = null;
        }

        return temp.getValue();
    }

    @Override
    public int Size() {
        // Implement Size logic here
        return size;
    }

    /* 
    public static void main(String[] args)
    {
        NodeQueue nq = new NodeQueue();
        System.out.println(nq.Size());
        nq.enqueue("First Node");
        System.out.println(nq.Size());
        nq.enqueue("Second Node");
        nq.enqueue("Third Node");
        System.out.println(nq.Size());

        Node n = nq.getFirst();
        System.out.println("\n"+n);
        while(n.getNext() != null)
        {
            n = n.getNext();
            System.out.println(n);
        }
        nq.dequeue();
        System.out.println(nq.Size());


    }
    */

}
