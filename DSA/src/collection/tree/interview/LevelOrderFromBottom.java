package collection.tree.interview;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

//This code is very simple what all we need to do is print it from bottim
public class LevelOrderFromBottom {
    public static void main(String[] args)
    {
          /*
                  3
                 / \
                9   20
                   /  \
                  15   7
        */

        TreeNode root = new TreeNode(3);

        root.left = new TreeNode(9);
        root.right = new TreeNode(20);

        root.right.left = new TreeNode(15);
        root.right.right = new TreeNode(7);

        LevelOrderFromBottom bfs = new LevelOrderFromBottom();

        List<List<Integer>> result = bfs.levelOrder(root);

        System.out.println(result);
    }
    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    public List<List<Integer>> levelOrder(TreeNode root){

        LinkedList<List<Integer>> result = new LinkedList<>();
        if(root==null)
        {
            return result;
        }
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        while(!queue.isEmpty())
        {
            int level = queue.size();
            List<Integer> list = new ArrayList<>();
            for(int i =0 ;i<level;i++)
            {
                TreeNode current = queue.poll();
                list.add(current.val);
                if(current.left!=null)
                {
                    queue.offer(current.left);
                }
                if(current.right!=null)
                {
                    queue.offer(current.right);
                }
            }
            result.addFirst(list);

        }

        return result;
    }
}
