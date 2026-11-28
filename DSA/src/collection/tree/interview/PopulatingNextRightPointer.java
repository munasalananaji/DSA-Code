package collection.tree.interview;

//This code is very simple what all we need to do is print it from bottim
public  class PopulatingNextRightPointer {
    public static void main(String[] args)
    {
          /*
                   1
                 /  \
                2 -> 3
              / \   / \
             4 -> 5  6->7
        */

        TreeNode root = new TreeNode(1);

        root.left = new TreeNode(2);
        root.right = new TreeNode(3);

        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);

        root.right.left = new TreeNode(6);
        root.right.right = new TreeNode(7);

        PopulatingNextRightPointer bfs = new PopulatingNextRightPointer();

        TreeNode result = bfs.connect(root);

//        System.out.println(result);
        bfs.printNextPointers(root);
    }
    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
        TreeNode next;

        TreeNode(int val) {
            this.val = val;
        }
    }



    public void printNextPointers(TreeNode root) {

        TreeNode leftMost = root;

        while (leftMost != null) {

            TreeNode current = leftMost;

            while (current != null) {

                System.out.print(current.val + " -> ");

                current = current.next;
            }

            System.out.println("NULL");

            leftMost = leftMost.left;
        }
    }


    public TreeNode connect(TreeNode root){
        TreeNode leftMost = root;
        if(leftMost == null)
        {
            return null;
        }
        while (leftMost.left!=null)
        {
            TreeNode current = leftMost;
            while(current!=null)
            {
                current.left.next = current.right;
                if(current.next!=null)
                {
                    current.right.next = current.next.left;;
                }
                current = current.next;
            }
            leftMost = leftMost.left;
        }
        return root;
    }

}

