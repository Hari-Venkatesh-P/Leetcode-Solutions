package neetcode.bst;

import java.util.LinkedList;
import java.util.Queue;

public class BinarySearchTree {
    TreeNode root;

    public BinarySearchTree() {
        this.root = null;
    }

    public TreeNode insertNode(TreeNode rootNode, TreeNode valueNode) {
        if (rootNode == null) {
            rootNode = valueNode;
        } else {
            if (valueNode.value < rootNode.value) {
                rootNode.left = insertNode(rootNode.left, valueNode);
            } else {
                rootNode.right = insertNode(rootNode.right, valueNode);
            }
        }
        return rootNode;
    }

    public void inorderTraversal(TreeNode root) {
        if (root != null) {
            inorderTraversal(root.left);
            System.out.println(root.value);
            inorderTraversal(root.right);
        }
    }

    public void preorderTraversal(TreeNode root) {
        if (root != null) {
            System.out.println(root.value);
            preorderTraversal(root.left);
            preorderTraversal(root.right);
        }
    }

    public void postorderTraversal(TreeNode root) {
        if (root != null) {
            postorderTraversal(root.left);
            postorderTraversal(root.right);
            System.out.println(root.value);
        }
    }

    public void breadthFirstTraversal() {
        TreeNode root = this.root;
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        while (!queue.isEmpty()) {
            TreeNode node = queue.poll();
            System.out.println(node.value);
            if (node != null) {
                if (node.left != null) {
                    queue.add(node.left);
                }
                if (node.right != null) {
                    queue.add(node.right);
                }
            }

        }
    }
}

class TreeNode {
    int value;
    TreeNode left;
    TreeNode right;

    public TreeNode(int value) {
        this.value = value;
    }

    public TreeNode(int value, TreeNode left, TreeNode right) {
        this.value = value;
        this.left = left;
        this.right = right;
    }

}