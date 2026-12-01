package collection.tree.interview;


//This uses the post order
public class DiameterOfBinaryTree {

    int diameter =0;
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
        DiameterOfBinaryTree ref = new DiameterOfBinaryTree();
        int diameter = ref.diameter(root);
        System.out.println("The diameter of the tree is "+diameter);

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

    public int diameter(TreeNode root)
    {
        height(root);
        return diameter;
    }

    private int height(TreeNode root) {
        if(root==null)
        {
            return 0;
        }
        int left = height(root.left);
        int right = height(root.right);
        int dia = left+right;
        diameter = Math.max(dia, diameter);

        return Math.max(left,right)+1;

    }
}
