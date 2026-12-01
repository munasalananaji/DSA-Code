package collection.tree.interview;

public class IsPathSum {
    static class  TreeNode{
        int value;
        TreeNode right;
        TreeNode left;
        public TreeNode(int value)
        {
            this.value = value;
        }
    }
    
    public  static  void main(String[] args)
    {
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
        IsPathSum sum  = new IsPathSum();
      boolean res =  sum.hasPathSum(root, 13);
        System.out.println("The result is  "+res);
    }

    public boolean hasPathSum(TreeNode node, int targetSum)
    {
        if(node ==null )
        {
            return false;
        }
        //At leaf node check teh target so that path will be return true
        if(node.value == targetSum && node.left==null &&  node.right==null)
        {
            return true;
        }
        targetSum = targetSum- node.value;
       boolean left =  hasPathSum(node.left, targetSum);
       boolean right = hasPathSum(node.right, targetSum);

       return left || right;
    }
}
