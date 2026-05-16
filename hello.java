

public class hello
{
    public static void main(String[] args) 
    {
        BinaryTree tree = new BinaryTree();

        tree.insert(8);
        tree.insert(4);
        tree.insert(6);
        tree.insert(11);
        tree.insert(2);

        tree.inOrder();

    }
}