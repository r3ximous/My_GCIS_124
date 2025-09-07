package main.java.unit06;

public class Client {
    public static void main(String[] args) {
        BinaryTree bt = new BinaryTree();

        bt.add(5);
        
        bt.add(4);
        bt.add(8);

        bt.add(3);
        bt.add(2);

        bt.add(7);
        bt.add(9);

        bt.add(6);

        bt.traverseLevelOrder();
        System.out.println("\n");
        bt.traverseInOrder(bt.root);
        System.out.println("\n");
        bt.traversePreOrder(bt.root);
        System.out.println("\n");
        bt.traversePostOrder(bt.root);
        System.out.println("\n");

    }
}
