package main.java.unit06;

import java.util.Queue;
import java.util.LinkedList;

public class BinaryTree {
    
    BinaryNode root;

    public void add(int value) 
    {
        root = addRecursive(root, value);
    }

    private BinaryNode addRecursive(BinaryNode current, int value) {
        if (current == null) 
        {
            return new BinaryNode(value);
        }
        else if (value < current.value) 
        {
            current.leftSubtree = addRecursive(current.leftSubtree, value);
        } 
        else if (value > current.value) 
        {
            current.rightSubtree = addRecursive(current.rightSubtree, value);
        }else{
            return current;
        }
        return current;
    }

    /*
     * This method traverses the tree line by line
     */
    public void traverseLevelOrder() 
    {
        System.out.println("Level Order Traversal");
        if (root == null) 
        {
            return;
        }

        // Create a queue and add the root node to it
        Queue<BinaryNode> nodes = new LinkedList<>();
        nodes.add(root);

        while (!nodes.isEmpty()) 
        {
            BinaryNode node = nodes.remove();
            System.out.print(" " + node.value);

            if (node.leftSubtree != null) 
            {
                nodes.add(node.leftSubtree);
            }

            if (node.rightSubtree != null) 
            {
                nodes.add(node.rightSubtree);
            }
        }
    }

    /*
     * This method traverses the tree in in-order
     */
    public void traverseInOrder(BinaryNode node) 
    {
        if (node != null) 
        {
            traverseInOrder(node.leftSubtree);
            System.out.print(" " + node.value);
            traverseInOrder(node.rightSubtree);
        }
    }

    /*
     * This method traverses the tree in pre-order
     */
    public void traversePreOrder(BinaryNode node)
    {
        if (node != null) 
        {
            System.out.print(" " + node.value);
            traversePreOrder(node.leftSubtree);
            traversePreOrder(node.rightSubtree);
        }
    }

    /*
     * This method traverses the tree in post-order
     */
    public void traversePostOrder(BinaryNode node)
    {
        if (node != null) 
        {
            traversePostOrder(node.leftSubtree);
            traversePostOrder(node.rightSubtree);
            System.out.print(" " + node.value);
        }
    }
}
