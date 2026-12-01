package collection.tree.interview;

public class ValidBinaryTreeCheck {
    int diameter =0;
    static void main(String[] args) {

        /*
                  5
               /    \
              3      10
             / \     /
           2    4   9


         */

        TreeNode root = new TreeNode(5);

        root.left = new TreeNode(3);
        root.right = new TreeNode(10);

        root.left.left = new TreeNode(2);
        root.left.right = new TreeNode(4);

        root.right.left = new TreeNode(9);

        ValidBinaryTreeCheck ref = new ValidBinaryTreeCheck();
        boolean isValid = ref.isValidBST(root);
        System.out.println("Is a valid binary tree...? "+isValid);

    }

    private boolean isValidBST(TreeNode root) {
        return helper(root, null, null);
    }

    private boolean helper(TreeNode node, Integer low, Integer high) {
        if(node == null)
        {
            return true;
        }
        if(low!=null && low >= node.value)
        {
            return false;
        }
        if(high!=null && high <=node.value)
        {
            return false;
        }
        boolean left = helper(node.left, low, node.value);
        boolean right  = helper(node.right, node.value, high);
        return left && right;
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
}
