package collection.tree.interview;

import java.util.*;

//The answer to be return is give/return me the element right next to the target element ( int the below main
//- example if 9 is given right successor would be the 2.
public class BinaryTreeZigZagLevel {
    static void main(String[] args) {
        /*
                 1
               /   \
              2     3
             / \   / \
           4    5 6   7
              / \    / \
             8  9   10  11
                     \
                      12
        */



        TreeNode root = new TreeNode(1);

        root.left = new TreeNode(2);
        root.right = new TreeNode(3);

        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);

        root.right.left = new TreeNode(6);
        root.right.right = new TreeNode(7);

        root.left.right.left = new TreeNode(8);
        root.left.right.right = new TreeNode(9);

        root.right.right.left = new TreeNode(10);
        root.right.right.right = new TreeNode(11);

        root.right.right.left.right = new TreeNode(12);


        BinaryTreeZigZagLevel avg = new BinaryTreeZigZagLevel();
        List<List<Integer>> res = avg.zigZagLevelPrint(root);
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

    public List<List<Integer>> zigZagLevelPrint(TreeNode root)
    {

        List<List<Integer>> result = new ArrayList<>();
        Deque<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        boolean reverse = false;
        if(root ==null)
        {
            return result;
        }
        while(!queue.isEmpty())
        {
            int size = queue.size();
            List<Integer> currentList = new ArrayList<>();
            for (int i = 0; i < size; i++) {
            if(!reverse) {

                    TreeNode current = queue.poll();
                    assert current != null;
                    currentList.add(current.val);
                    if (current.left != null) {
                        queue.offer(current.left);
                    }
                    if (current.right != null) {
                        queue.offer(current.right);
                    }
                }

            else {
                //Now have to remove  from the last

                TreeNode current = queue.pollLast();
                assert current != null;
                currentList.add(current.val);

                if (current.right != null) {
                    //Since removing from the last instead of adding at last add in first
                    queue.offerFirst(current.right);
                }
                if (current.left != null) {
                    queue.offerFirst(current.left);
                }
            }
            }

            result.add(currentList);
            reverse = !reverse;

        }
        return result;
    }
}
