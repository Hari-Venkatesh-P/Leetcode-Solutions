package neetcode.bst;

import java.util.LinkedList;
import java.util.Queue;

public class IsSubTree {

    public static boolean isSameTree(TreeNode p, TreeNode q) {
        Queue<TreeNode> queueX = new LinkedList<>();
        queueX.add(p);

        Queue<TreeNode> queueY = new LinkedList<>();
        queueY.add(q);

        while (!queueX.isEmpty() && !queueY.isEmpty()) {
            int lengthX = queueX.size();
            int lengthY = queueY.size();
            if (lengthX != lengthY) {
                return false;
            }
            for (int i = 0; i < lengthX; i++) {
                TreeNode nodeX = queueX.poll();
                TreeNode nodeY = queueY.poll();

                if (nodeX == null && nodeY == null) {
                    continue;
                }
                if (nodeX == null || nodeY == null || nodeX.value != nodeY.value) {
                    return false;
                }
                queueX.add(nodeX.left);
                queueX.add(nodeX.right);
                queueY.add(nodeY.left);
                queueY.add(nodeY.right);
            }
        }
        return true;
    }

    public static boolean isSubtree(TreeNode root, TreeNode subRoot) {
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        while (!queue.isEmpty()) {
            TreeNode node = queue.poll();
            if (node != null) {
                if(node.value == subRoot.value && isSameTree(node, subRoot)) {
                    return true;
                }
                TreeNode tempNode = node.left;
                node.left = node.right;
                node.right = tempNode;
                if (node.left != null) {
                    queue.add(node.left);
                }
                if (node.right != null) {
                    queue.add(node.right);
                }
            }
        }
        return false;
    }
    
    public static void main(String[] args) {
        BinarySearchTree bst = new BinarySearchTree();
        bst.root = bst.insertNode(bst.root, new TreeNode(3));
        bst.insertNode(bst.root, new TreeNode(1));
        bst.insertNode(bst.root, new TreeNode(4));
        bst.insertNode(bst.root, new TreeNode(2));

        BinarySearchTree bst1 = new BinarySearchTree();
        bst1.root = bst1.insertNode(bst1.root, new TreeNode(3));
        bst1.insertNode(bst1.root, new TreeNode(1));
        bst1.insertNode(bst1.root, new TreeNode(4));
        bst1.insertNode(bst1.root, new TreeNode(2));

        System.out.println(isSubtree(bst.root, bst1.root));
    }
}
