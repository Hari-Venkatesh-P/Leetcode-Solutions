package neetcode.attempted_problems;

import java.util.Optional;

import neetcode.linkedlist.LinkedList;


public class MergeKSortedLists {

    public static ListNode addElement(ListNode node, int value) {
        ListNode newNode = new ListNode(value, null);
        if (node != null) {
            ListNode temp = node;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newNode;
        } else {
            node = newNode;
        }
        return node;
    }

    public static ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode resultNode = null;
        ListNode list1P = list1;
        ListNode list2P = list2;

        while (list1P != null && list2P != null) {
            int list1Val = list1P.value;
            int list2Val = list2P.value;
            if (list1Val <= list2Val) {
                resultNode = addElement(resultNode, list1Val);
                list1P = Optional.ofNullable(list1P).map(node -> node.next).orElse(null);
            } else {
                resultNode = addElement(resultNode, list2Val);
                list2P = Optional.ofNullable(list2P).map(node -> node.next).orElse(null);
            }
        }

        while (list1P != null) {
            resultNode = addElement(resultNode, list1P.value);
            list1P = Optional.ofNullable(list1P).map(node -> node.next).orElse(null);
        }

        while (list2P != null) {
            resultNode = addElement(resultNode, list2P.value);
            list2P = Optional.ofNullable(list2P).map(node -> node.next).orElse(null);
        }

        return resultNode;
    }

    public static ListNode mergeKLists(ListNode[] lists) {
        ListNode resultList = null;
        for (ListNode listNode : lists) {
            resultList = mergeTwoLists(resultList, listNode);
        }
        return resultList;
    }

    public static void main(String[] args) {
        LinkedList list1 = new LinkedList();
        list1.addElements(new int[] { 1, 4, 5 });
        LinkedList list2 = new LinkedList();
        list2.addElements(new int[] { 1, 3, 4 });
        LinkedList list3 = new LinkedList();
        list3.addElements(new int[] { 2, 6 });
        // ListNode[] lists = new ListNode[] { list1.head, list2.head, list3.head };
        // mergeKLists(lists);
    }
}
