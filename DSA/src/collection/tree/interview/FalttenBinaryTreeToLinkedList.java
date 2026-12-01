package collection.tree.interview;

public class FalttenBinaryTreeToLinkedList {
    int diameter =0;
    static void main(String[] args) {

        /*
                  1
               /    \
              2      5
             / \      \
           3    4      6

         */

        TreeNode root = new TreeNode(1);

        root.left = new TreeNode(2);
        root.right = new TreeNode(5);

        root.left.left = new TreeNode(3);
        root.left.right = new TreeNode(4);
        root.right.right = new TreeNode(6);

        FalttenBinaryTreeToLinkedList ref = new FalttenBinaryTreeToLinkedList();
        ref.flattenBinaryTree(root);


    }

    private void flattenBinaryTree(TreeNode node) {
        TreeNode current = node;
        while(current!=null)
        {
            if(current.left!=null)
            {
                TreeNode temp = current.left;
                while(temp.right!=null)
                {
                    temp = temp.right;
                }
                temp.right = current.right;
                current.right = current.left;
                current.left = null;
            }
            current = current.right;
        }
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
