package neetcode.bst;

import java.util.LinkedList;
import java.util.Queue;

public class MaxDepth {

    public static int maxDepth(TreeNode root) {
         if(root == null) {
            return 0;
        }
        int level = 0;
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        while (!queue.isEmpty()) {
            int length = queue.size();
            for (int i = 0; i < length; i++) {
                TreeNode node = queue.poll();
                if (node != null) {
                    if (node.left != null) {
                        queue.add(node.left);
                    }
                    if (node.right != null) {
                        queue.add(node.right);
                    }
                }
            }
            level++;
        }
        return level;
    }

    public static void main(String[] args) {
        BinarySearchTree bst = new BinarySearchTree();
        bst.root = bst.insertNode(bst.root, new TreeNode(3));
        bst.insertNode(bst.root, new TreeNode(1));
        bst.insertNode(bst.root, new TreeNode(4));
        bst.insertNode(bst.root, new TreeNode(2));
        System.out.println(maxDepth(bst.root));
    }
    
}
