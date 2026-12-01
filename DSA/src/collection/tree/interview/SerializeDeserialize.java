package collection.tree.interview;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SerializeDeserialize {

    public static void main(String[] args) {
        SerializeDeserialize codec = new SerializeDeserialize();

        // Example tree:
        //       1
        //      / \
        //     2   3
        //    /   / \
        //   4   5   6
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.left.left = new TreeNode(4);
        root.right = new TreeNode(3);
        root.right.left = new TreeNode(5);
        root.right.right = new TreeNode(6);

        List<String> serialized = codec.serialize(root);
        TreeNode restored = codec.deserialize(serialized);

        System.out.println("Original tree preorder:    ");
        printPreorder(root);

        System.out.println("\nSerialized tree: " + serialized);

        System.out.println("Deserialized tree preorder:");
        printPreorder(restored);
        System.out.println();
    }


    private static void printPreorder(TreeNode node) {
        if (node == null) {
            System.out.print("null ");
            return;
        }

        System.out.print(node.value + " ");
        printPreorder(node.left);
        printPreorder(node.right);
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

    public List<String> serialize(TreeNode node)
    {
        List<String> list = new ArrayList<>();
        helper(node, list);
        return list;
    }

    private void helper(TreeNode node, List<String> list) {
        if(node==null)
        {
            list.add("null");
            return;
        }
        list.add(String.valueOf(node.value));
        helper(node.left, list);
        helper(node.right, list);
    }

    TreeNode deserialize(List<String> list)
    {
        Collections.reverse(list);
        TreeNode res = helper2(list);
        return res;
    }

    private TreeNode helper2( List<String> list) {
        String val = list.remove(list.size()-1);
        if(val.equalsIgnoreCase("Null"))
        {
          return null;
        }

        TreeNode node = new TreeNode(Integer.parseInt(val));
        node.left = helper2(list);
       node.right = helper2(list);
       return node;


    }


}
