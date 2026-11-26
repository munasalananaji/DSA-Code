package collection.tree.interview;

import java.util.LinkedList;
import java.util.List;
import java.util.ArrayList;
import java.util.Queue;

public class BFSlevelOrder {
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

        BFSlevelOrder bfs = new BFSlevelOrder();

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

        List<List<Integer>> result = new ArrayList<>();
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
            result.add(list);

        }

        return result;
    }
}
