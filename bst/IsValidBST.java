package neetcode.bst;

import java.util.LinkedList;
import java.util.Queue;

public class IsValidBST {

    public static boolean isValidBST(TreeNode root) {
        if (root == null) {
            return true;
        }
        Queue<NodeInfo> queue = new LinkedList<>();
        queue.add(new NodeInfo(root, Long.MIN_VALUE, Long.MAX_VALUE));
        while (!queue.isEmpty()) {
            NodeInfo info = queue.poll();
            TreeNode node = info.node;
            if (node.value <= info.min || node.value >= info.max) {
                return false;
            }
            if (node != null) {
                if (node.left != null) {
                    queue.add(new NodeInfo(node.left, info.min, node.value));
                }
                if (node.right != null) {
                    queue.add(new NodeInfo(node.right, node.value, info.max));
                }
            }
        }
        return true;
    }

    public static void main(String[] args) {
        BinarySearchTree bst = new BinarySearchTree();
        bst.root = bst.insertNode(bst.root, new TreeNode(3));
        bst.insertNode(bst.root, new TreeNode(1));
        bst.insertNode(bst.root, new TreeNode(4));
        bst.insertNode(bst.root, new TreeNode(2));
        System.out.println(isValidBST(bst.root));
    }
}

class NodeInfo {
    TreeNode node;
    long min, max;

    NodeInfo(TreeNode node, long min, long max) {
        this.node = node;
        this.min = min;
        this.max = max;
    }
}