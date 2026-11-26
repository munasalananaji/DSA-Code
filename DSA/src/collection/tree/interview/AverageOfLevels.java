package collection.tree.interview;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

//Average of levels when it comes to levels use BFS(breadth force search)
public class AverageOfLevels {
    static void main(String[] args) {
        /*
                   3
                 /   \
                9     20
               / \    /  \
             10   16  15   7
        */

       TreeNode root = new TreeNode(3);

        root.left = new TreeNode(9);
        root.right = new TreeNode(20);


        root.left.left = new TreeNode(10);
        root.left.right = new TreeNode(16);

        root.right.left = new TreeNode(15);
        root.right.right = new TreeNode(7);
        AverageOfLevels avg = new AverageOfLevels();
        List<Double> res = avg.averageOfLevels(root);
        System.out.println(res);
        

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

    public List<Double> averageOfLevels(TreeNode root)
    {
        List<Double> result = new ArrayList<>();
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        if(root ==null)
        {
            return result;
        }
        while(!queue.isEmpty())
        {
            int size = queue.size();
            int sum = 0;
            for(int i =0; i<size;i++)
            {
                TreeNode current = queue.poll();
                assert current != null;
                sum = sum+current.val;
                if(current.left!=null)
                {
                    queue.offer(current.left);
                }
                if(current.right!=null)
                {
                    queue.offer(current.right);
                }
            }
            double avg = (double) sum /size;
            result.add(avg);
        }
        return result;
    }
}
