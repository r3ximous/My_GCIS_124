package main.java.unit06;

public class BinaryNode {
    
    BinaryNode leftSubtree;
    BinaryNode rightSubtree;
    int value;

    public BinaryNode(int value) 
    {
        this.value = value;
        leftSubtree = rightSubtree = null;
    }

    public BinaryNode getLeftSubtree() 
    {
        return leftSubtree;
    }

    public void setLeftSubtree(BinaryNode leftSubtree) 
    {
        this.leftSubtree = leftSubtree;
    }

    public BinaryNode getRightSubtree() 
    {
        return rightSubtree;
    }

    public void setRightSubtree(BinaryNode rightSubtree) 
    {
        this.rightSubtree = rightSubtree;
    }

    public int getValue() 
    {
        return value;
    }

    public void setValue(int value) 
    {
        this.value = value;
    }

    @Override
    public String toString() 
    {
        return "BinaryNode{values=<" + value + ">, leftSubtree=<" + leftSubtree + ">, rightSubtree=<" + rightSubtree + ">}";
    }
}
