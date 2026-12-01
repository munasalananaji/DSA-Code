package collection.tree.interview;

public class FindPathWithArray {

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
        FindPathWithArray ref = new FindPathWithArray();
        int arr[] = {1,2,5,6};
        boolean pathExists = ref.findPathWithArray(root, arr);
        System.out.println("The path of the tree is "+pathExists);

    }

    private boolean findPathWithArray(TreeNode node, int[] arr) {
      return  helper(node, 0, arr);

    }

    private boolean helper(TreeNode node, int index, int[] arr) {
        if(node==null)
        {
            return false;
        }
        if(index>= arr.length || arr[index]!= node.value)
        {
            return false;
        }
        if(node.left==null && node.right==null && index == arr.length-1)
        {
            return true;
        }
        boolean left = helper(node.left, index+1, arr);
        boolean right = helper(node.right, index+1, arr);
        return left || right;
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
