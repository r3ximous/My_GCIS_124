package main.java.unit08;

public interface Queue<E>{
    
    public void enqueue (E element);

    public E dequeue();

    public int size();
}
