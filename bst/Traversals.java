package neetcode.bst;

import java.util.ArrayList;
import java.util.List;

public class Traversals {

    public static void inorder(TreeNode root, List<Integer> result) {
        if (root != null) {
            inorder(root.left, result);
            result.add(root.value);
            inorder(root.right, result);
        }
    }

    public static void preorder(TreeNode root, List<Integer> result) {
        if (root != null) {
            result.add(root.value);
            preorder(root.left, result);
            preorder(root.right, result);
        }
    }

    public static void postorder(TreeNode root, List<Integer> result) {
        if (root != null) {
            postorder(root.left, result);
            postorder(root.right, result);
            result.add(root.value);
        }
    }

    public static List<Integer> doTraversal(TreeNode root, String option) {
        List<Integer> result = new ArrayList<>();
        if (option.equalsIgnoreCase("inorder")) {
            inorder(root, result);
        } else if(option.equalsIgnoreCase("preorder")){
            preorder(root, result);
        } else {
            postorder(root, result);
        }
        return result;
    }

    public static void main(String[] args) {
        BinarySearchTree bst = new BinarySearchTree();
        bst.root = bst.insertNode(bst.root, new TreeNode(3));
        bst.insertNode(bst.root, new TreeNode(1));
        bst.insertNode(bst.root, new TreeNode(4));
        bst.insertNode(bst.root, new TreeNode(2));
        System.out.println(doTraversal(bst.root, "inorder"));
        System.out.println(doTraversal(bst.root, "preorder"));
        System.out.println(doTraversal(bst.root, "postorder"));

    }
}
