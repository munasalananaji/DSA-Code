package collection.tree.interview;

import java.util.Stack;

//Not really important same as queue we used
public class DFSUsingStack {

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
        DFSUsingStack d = new DFSUsingStack();
        d.dfs(root);
    }

    static class TreeNode {
        int value;
        TreeNode right;
        TreeNode left;

        public TreeNode(int value) {
            this.value = value;
        }

    }

    void dfs(TreeNode node)
    {
        if(node == null)
        {
            return ;
        }
        Stack<TreeNode> stack = new Stack<>();
        stack.push(node);
        while(!stack.isEmpty())
        {
            TreeNode current  = stack.pop();
            System.out.print(current.value+", ");
            //PreOrder traversal
            if (current.right != null) {
                stack.push(current.right);
            }
            if (current.left != null) {
                stack.push(current.left);
            }
        }


    }
}
