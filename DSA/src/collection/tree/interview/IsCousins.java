package collection.tree.interview;

public class IsCousins {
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
        IsCousins isCousins = new IsCousins();
        boolean res=  isCousins.checkIsCousins(root, 5,4);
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

    public boolean checkIsCousins(TreeNode node, int a, int b)
    {
        TreeNode aa = findNode(node, a);
        TreeNode bb = findNode(node, b);

        return (
                level(node,aa,0) == level(node, bb, 0) && !isSibbling(node, aa,bb)
                );
    }

    private int level(TreeNode node, TreeNode aa, int lev) {
        if(node ==null)
        {
            return 0;
        }
        if(node==aa)
        {
            return lev;
        }
        int l =level(node.left, aa,lev+1);
        if(l!=0)
        {
            return l;
        }
        return level(node.right,aa, lev+1);
    }

    TreeNode findNode(TreeNode node, int x)
    {
        if(node == null)
        {
            return null;
        }
        if(node.value == x)
        {
            return node;
        }
        TreeNode n = findNode(node.left, x);
        if(n!=null)
        {
            return  n;
        }
        return findNode(node.right, x);
    }

    boolean isSibbling(TreeNode node,TreeNode aa, TreeNode bb)
    {
        if(node==null)
        {
            return false;
        }

        return (
                (node.left==aa  && node.right==bb) || (node.right==aa && node.left==bb) ||
                        isSibbling(node.left , aa, bb) || isSibbling(node.right,aa,bb)
        );
    }
}
