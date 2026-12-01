package collection.tree.interview;

public class SumOfAllNumsInPath {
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
        SumOfAllNumsInPath sum = new SumOfAllNumsInPath();
      int res =   sum.sumPath(root);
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

    int sumPath(TreeNode node)
    {
        return  helper(node,0);
    }

    int helper(TreeNode node, int sum)
    {
        if(node ==null)
        {
            return 0;
        }
        sum = sum*10 + node.value;
        if(node.left==null && node.right ==null)
        {
            return sum;
        }

        return helper(node.left, sum)+helper(node.right,sum);

    }
}
