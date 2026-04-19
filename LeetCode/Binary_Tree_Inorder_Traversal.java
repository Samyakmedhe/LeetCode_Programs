import java.util.List;
import java.util.ArrayList;

public class Binary_Tree_Inorder_Traversal
{
    int val;
    Binary_Tree_Inorder_Traversal left;
    Binary_Tree_Inorder_Traversal right;

    // Constructors
    Binary_Tree_Inorder_Traversal() {}

    Binary_Tree_Inorder_Traversal(int val)
    {
        this.val = val;
    }

    Binary_Tree_Inorder_Traversal(int val,
                                  Binary_Tree_Inorder_Traversal left,
                                  Binary_Tree_Inorder_Traversal right)
    {
        this.val = val;
        this.left = left;
        this.right = right;
    }

    // Inorder Traversal Logic
    public static void inorder(Binary_Tree_Inorder_Traversal node,
                               List<Integer> result)
    {
        if (node == null)
            return;

        inorder(node.left, result);
        result.add(node.val);
        inorder(node.right, result);
    }

    // Main method for testing
    public static void main(String[] args)
    {
        /*
              1
               \
                2
               /
              3
        */

        Binary_Tree_Inorder_Traversal root =
            new Binary_Tree_Inorder_Traversal(1);

        root.right = new Binary_Tree_Inorder_Traversal(2);
        root.right.left = new Binary_Tree_Inorder_Traversal(3);

        List<Integer> result = new ArrayList<>();
        inorder(root, result);

        System.out.println("Inorder Traversal: " + result);
    }
}
