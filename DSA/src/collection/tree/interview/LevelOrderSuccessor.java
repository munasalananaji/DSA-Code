package collection.tree.interview;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

//The answer to be return is give/return me the element right next to the target element ( int the below main
//- example if 9 is given right successor would be the 2.
public class LevelOrderSuccessor {
    static void main(String[] args) {
        /*
                 3
               /   \
              4     8
             / \   / \
           12  14 7   11
              / \     /
             36  9   2
                     \
                      44
        */


        TreeNode root = new TreeNode(3);

        root.left = new TreeNode(4);
        root.right = new TreeNode(8);

// Level 2
        root.left.left = new TreeNode(12);
        root.left.right = new TreeNode(14);

        root.right.left = new TreeNode(7);
        root.right.right = new TreeNode(11);

// Level 3
        root.left.right.left = new TreeNode(36);
        root.left.right.right = new TreeNode(9);

        root.right.right.left = new TreeNode(2);

// Level 4
        root.right.right.left.right = new TreeNode(44);

        LevelOrderSuccessor avg = new LevelOrderSuccessor();
        TreeNode res = avg.levelOrderSuccessor(root,2);
        System.out.println(res!=null ? res.val : "null");
        

    }
    static class TreeNode
    {
        int val;
        TreeNode left;
        TreeNode right;

        public TreeNode(int val)
        {
            this.val = val;
        }
    }

    public TreeNode levelOrderSuccessor(TreeNode root, int target)
    {

        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        if(root ==null)
        {
            return null;
        }
        while(!queue.isEmpty())
        {
            int size = queue.size();
            for(int i =0; i<size;i++)
            {
                TreeNode current = queue.poll();

                assert current!=null;
                if(current.left != null)
                {
                    queue.offer(current.left);
                }
                if(current.right != null)
                {
                    queue.offer(current.right);
                }
                if(current.val==target)
                {
                    return queue.peek();
                }
            }

        }
        return null;
    }
}
