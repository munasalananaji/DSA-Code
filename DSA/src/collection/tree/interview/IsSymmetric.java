package collection.tree.interview;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class IsSymmetric {
    static void main(String[] args) {

        /*
                  1
               /    \
              2      2
             / \    /  \
           2    4   3   4
         */

        TreeNode root = new TreeNode(1);

        root.left = new TreeNode(2);
        root.right = new TreeNode(2);

        root.left.left = new TreeNode(3);
        root.left.right = new TreeNode(4);

        root.right.left = new TreeNode(4);
        root.right.right = new TreeNode(3);
        IsSymmetric sym = new IsSymmetric();
        boolean res=  sym.isSymetricCheck(root);
        System.out.println(res);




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

    public boolean isSymetricCheck(TreeNode node)
    {
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(node.left);
        queue.add(node.right);
        while(!queue.isEmpty())
        {
            TreeNode left = queue.poll();
            TreeNode right = queue.poll();
            if(right==null && left ==null)
            {
              continue;
            }
            if(right==null || left ==null)
            {
                return false;
            }
            if(right.value != left.value)
            {
                return false;
            }
            queue.add(left.left);
            queue.add(right.right);
            queue.add(left.right);
            queue.add(right.left);
        }


        return true;
    }
}
