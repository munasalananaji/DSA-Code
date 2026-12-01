package collection.tree.interview;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class RightSideView {
    static void main(String[] args) {

        /*
                 1
               /   \
              2     3
             /       \
           5          4
         */

        TreeNode root = new TreeNode(1);

        root.left = new TreeNode(2);
        root.right = new TreeNode(3);

        root.left.left = new TreeNode(5);
//        root.left.right = new TreeNode(14);

//        root.right.left = new TreeNode(7);
        root.right.right = new TreeNode(4);
        RightSideView rightSideView = new RightSideView();
       List<Integer> res=  rightSideView.rightOrder(root);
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

    public List<Integer> rightOrder(TreeNode node)
    {
        List<Integer> result = new ArrayList<>();
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(node);
        while(!queue.isEmpty())
        {
            int size = queue.size();

            for(int i =0; i<size; i++)
            {
                TreeNode current = queue.poll();
                assert current!=null;
                if(i==size-1)
                {
                    result.add(current.value);
                }

                if(current.left!=null)
                {
                    queue.offer(current.left);
                }
                if(current.right!=null)
                {
                    queue.offer(current.right);
                }

            }
        }
        return result;
    }
}
