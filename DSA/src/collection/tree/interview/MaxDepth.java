package collection.tree.interview;

import com.sun.source.tree.Tree;

public class MaxDepth {
    int diameter =0;
    static void main(String[] args) {

        /*
                  1
               /    \
              2      3
             / \
           4    5
                 \
                  6
         */

        TreeNode root = new TreeNode(1);

        root.left = new TreeNode(2);
        root.right = new TreeNode(3);

        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);
        root.left.right.right = new TreeNode(6);
        MaxDepth ref = new MaxDepth();
        int depth = ref.findMaxDepth(root);
        System.out.println("The depth of the tree is "+depth);

    }

    private int findMaxDepth(TreeNode node) {
        if(node ==null)
        {
            return 0;
        }
        int left = findMaxDepth(node.left);
        int right = findMaxDepth(node.right);
        return Math.max(left, right)+1;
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
