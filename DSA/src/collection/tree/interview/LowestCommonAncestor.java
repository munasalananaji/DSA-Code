package collection.tree.interview;

public class LowestCommonAncestor {
    static void main(String[] args) {

        /*
                    3
                  /   \
                 5     1
                / \   / \
               6   2 0   8
                  / \
                 7   4
        */

        // Create tree
        TreeNode root = new TreeNode(3);

        root.left = new TreeNode(5);
        root.right = new TreeNode(1);

        root.left.left = new TreeNode(6);
        root.left.right = new TreeNode(2);

        root.right.left = new TreeNode(0);
        root.right.right = new TreeNode(8);

        root.left.right.left = new TreeNode(7);
        root.left.right.right = new TreeNode(4);
        LowestCommonAncestor sym = new LowestCommonAncestor();
        TreeNode p = root.left;                 // Node 5
        TreeNode q = root.left.right.right;
        TreeNode res =  sym.lowestAnscestorCheck(root, p,q);
        System.out.println(res.value);




    }
    public TreeNode lowestAnscestorCheck(TreeNode root, TreeNode p, TreeNode q) {

        if(root ==null)
        {
            return null;
        }
        if(root ==p || root ==q)
        {
            return root;
        }
        TreeNode left = lowestAnscestorCheck(root.left, p, q);
        TreeNode right = lowestAnscestorCheck(root.right, p, q);

        if(left!=null && right!=null)
        {
            return root;
        }
        return  left ==null ? right :left;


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
