package main.java.unit05;

import java.util.Arrays;

public class ArrayQueue<N> implements Queue<N> {
    
    private int front;
    private int back;
    private int size;
    private String queue[]; //declaration of the array

    /*
     * This method adds a new element to the queue
     * @param size
     */
    public ArrayQueue(int sizeofq) 
    {
        front = back = 0;
        size = sizeofq ;
        queue = new String[size];
    }

    public void isEmpty() 
    {
        if (front == back) 
        {
            System.out.println("\nQueue is Empty\n");
            return;
        }
        
    }

    /*
     * This method adds a new element to the queue
     * @param the element to be added
     */
    public void enqueue(N element) {
        // If the queue is full
        if (back == size) 
        {
            System.out.println("\nQueue is full");
        }
        // Insert the element in its position
        else 
        {
            queue[back] = element.toString();
            back++;
        }
        return;
    }

    /*
     * This method removes the first element from the queue
     * @return the first element of the queue
     */
    public N dequeue()
    {
        // If the queue is empty
        isEmpty();

        // Remove the first element
        if (front < back)
        {
            for (int i = 0; i < back - 1; i++) 
            {
                queue[i] = queue[i + 1];
            }
            // Decrease the size of the queue
            back--;
            queue[back] = null;
        }
        return null; // Add the appropriate return statement here
    }

    public void queueDisplay()
    {
        int i; 
        isEmpty();

        for (i = front; i < back; i++) 
        {
            System.out.println("Index "+i+" is: "+queue[i]);
        }
        System.out.println(Arrays.toString(queue));
        return;
    }

    public void queueFront()
    {
        isEmpty();
        
        System.out.println("\nFront Element is: " + queue[front]);
        return;
    }

    public void queueBack()
    {
        isEmpty();

        System.out.println("\nBack Element is: " + queue[back - 1]);
        return;
    }

    // Implementing the size() method from the Queue interface
    public int Size() {
        return size;
    }

}
