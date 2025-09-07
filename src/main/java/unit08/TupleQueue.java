package main.java.unit08;

import java.util.LinkedList;

public class TupleQueue<E> {
    
    private LinkedList<PathTuple<E>> queue;

    public TupleQueue(){
        queue = new LinkedList<PathTuple<E>>();
    }

    public void enqueue(PathTuple<E> element){
        queue.add(element);
    }

    public PathTuple<E> dequeue(){
        return queue.remove();
    }

    public int size(){
        return queue.size();
    }

}
