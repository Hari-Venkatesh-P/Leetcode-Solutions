package neetcode.bst;

import java.util.LinkedList;
import java.util.Queue;

public class GoodNodes {

    public static int goodNodes(TreeNode root) {
        int goodNodes = 0;
        if (root == null) {
            return goodNodes;
        }
        Queue<NodeInfo> queue = new LinkedList<>();
        queue.add(new NodeInfo(root, Integer.MIN_VALUE));
        while (!queue.isEmpty()) {
            NodeInfo info = queue.poll();
            TreeNode node = info.node;
            int curMax = info.curMax;
            if (node.value >= curMax) {
                goodNodes++;
            }
            if (node != null) {
                if (node.left != null) {
                    queue.add(new NodeInfo(node.left, Math.max(curMax, node.value)));
                }
                if (node.right != null) {
                    queue.add(new NodeInfo(node.right, Math.max(curMax, node.value)));
                }
            }
        }
        return goodNodes;
    }

    public static void main(String[] args) {
        BinarySearchTree bst = new BinarySearchTree();
        bst.root = bst.insertNode(bst.root, new TreeNode(3));
        bst.insertNode(bst.root, new TreeNode(1));
        bst.insertNode(bst.root, new TreeNode(4));
        bst.insertNode(bst.root, new TreeNode(2));
        System.out.println(goodNodes(bst.root));
    }
}

class NodeInfo {
    TreeNode node;
    int curMax;

    NodeInfo(TreeNode node, int curMax) {
        this.node = node;
        this.curMax = curMax;
    }
}