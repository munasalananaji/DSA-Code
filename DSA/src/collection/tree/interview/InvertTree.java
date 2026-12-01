package collection.tree.interview;

import java.io.FilterOutputStream;

public class InvertTree {
    int diameter =0;
    static void main(String[] args) {

        /*
                  1
               /    \
              2      7
             / \    / \
           4    5  6   9


         */

        TreeNode root = new TreeNode(1);

        root.left = new TreeNode(2);
        root.right = new TreeNode(7);

        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);

        root.right.left = new TreeNode(6);
        root.right.right= new TreeNode(9);

        InvertTree in = new InvertTree();
        print(root, "", true);
       TreeNode res =  in.invert(root);
       print(res, "", true);


    }

    private TreeNode invert(TreeNode root) {
        TreeNode left = root.left;
        TreeNode right = root.right;
        return invertRecu(root);
    }

    private TreeNode invertRecu(TreeNode node) {

        if(node==null)
        {
            return node;
        }

       invertRecu(node.left);
       invertRecu(node.right);


        //swap
        TreeNode temp = node.left;
        node.left = node.right;
        node.right = temp;
        return node;

    }

    private static void print(
            TreeNode node, String prefix, boolean isLeft) {

        if (node == null) {
            return;
        }

        System.out.println(
                prefix + (isLeft ? "├── " : "└── ") + node.value
        );

        String childPrefix =
                prefix + (isLeft ? "│   " : "    ");

        print(node.left, childPrefix, true);
        print(node.right, childPrefix, false);
    }

    static class  TreeNode{
        int value;
        TreeNode right;
        TreeNode left;
        public TreeNode(int value)
        {
            this.value = value;
        }
    }
}
