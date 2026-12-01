package collection.tree.interview;

import java.util.Arrays;

public class BuildTree {
    static class  TreeNode{
        int value;
        TreeNode right;
        TreeNode left;
        public TreeNode(int value)
        {
            this.value = value;
        }
    }


    public static void main(String[] args) {

        /*
                    1
                   / \
                  2   3
                 / \ / \
                4  5 6  7

           Preorder  : 1 2 4 5 3 6 7
           Postorder : 4 5 2 6 7 3 1
        */

        int[] preOrder = {1, 2, 4, 5, 3, 6, 7};
        int[] postOrder = {4, 5, 2, 6, 7, 3, 1};

        BuildTree ref = new BuildTree();

        TreeNode root = ref.buildTreeMethod(preOrder, postOrder);

        System.out.println("========== CONSTRUCTED TREE ==========");

        System.out.print("Preorder traversal  : ");
        printPreOrder(root);

        System.out.print("\nInorder traversal   : ");
        printInOrder(root);

        System.out.print("\nPostorder traversal : ");
        printPostOrder(root);

        System.out.println();
    }



    // Preorder: Root -> Left -> Right
    private static void printPreOrder(TreeNode node) {

        if (node == null) {
            return;
        }

        System.out.print(node.value + " ");

        printPreOrder(node.left);
        printPreOrder(node.right);
    }

    // Inorder: Left -> Root -> Right
    private static void printInOrder(TreeNode node) {

        if (node == null) {
            return;
        }

        printInOrder(node.left);

        System.out.print(node.value + " ");

        printInOrder(node.right);
    }

    // Postorder: Left -> Right -> Root
    private static void printPostOrder(TreeNode node) {

        if (node == null) {
            return;
        }

        printPostOrder(node.left);
        printPostOrder(node.right);

        System.out.print(node.value + " ");
    }

    public TreeNode buildTreeMethod(int[] preOrder, int[] inOrder)
    {
        if(preOrder.length==0)
        {
            return null;
        }

        int root = preOrder[0];
        System.out.println(root);

        TreeNode node = new TreeNode(root);
        int index = 0;

        for(int i =0 ; i<preOrder.length;i++)
        {
            if(root == inOrder[i])
            {
                index = i;
            }
        }

        node.left = buildTreeMethod(Arrays.copyOfRange(preOrder, 1, index+1), Arrays.copyOfRange(inOrder,0, index));
        node.right = buildTreeMethod(Arrays.copyOfRange(preOrder, index+1, preOrder.length), Arrays.copyOfRange(inOrder, index+1, inOrder.length));

        return node;
    }
}
