package collection.tree.interview;

public class MaxPathSum {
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
        MaxPathSum sum = new MaxPathSum();
        int res =   sum.maxPathSum(root);
        System.out.println("The result of the numbers are "+res);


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

    int ans = Integer.MIN_VALUE;

    int maxPathSum(TreeNode root) {
        ans = Integer.MIN_VALUE;   // reset so the object can be reused
        sumPath(root);
        return ans;
    }
    int sumPath(TreeNode node)
    {
        if(node ==null)
        {
            return 0;
        }

       int left = sumPath(node.left);
        int right =  sumPath(node.right);
        //If left has the negative value
        left = Math.max(0, left);

        right = Math.max(0, right);

        int sum = left+right+node.value;

        ans = Math.max(sum, ans);

        return Math.max(left, right)+node.value;

    }


}
