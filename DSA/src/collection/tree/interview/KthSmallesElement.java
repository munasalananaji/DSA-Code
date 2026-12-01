package collection.tree.interview;

public class KthSmallesElement {
    static void main(String[] args) {

        /*
                  5
               /    \
              3      6
             / \
           2    4
          /
         1
         */

        TreeNode root = new TreeNode(5);

        root.left = new TreeNode(3);
        root.right = new TreeNode(6);

        root.left.left = new TreeNode(2);
        root.left.right = new TreeNode(4);
        root.left.left.left = new TreeNode(1);
        KthSmallesElement ref = new KthSmallesElement();
       TreeNode node =  ref.findKthElement(root, 6);
        System.out.println(node.value);



    }

     int count =0;
    private TreeNode findKthElement(TreeNode node, int k) {
        if(node ==null)
        {
            return null;
        }
        //Check on the left side first in order traversal
        TreeNode left = findKthElement(node.left, k);

        //If left not returns the null then it would be the answer since the condition returns the node when it equals to the count so it will travels
        if(left!=null)
        {
            return left;
        }

        count++;

        if(count == k)
        {
           return node;
        }

        return findKthElement(node.right, k);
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
