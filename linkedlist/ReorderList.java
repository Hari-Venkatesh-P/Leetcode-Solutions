package neetcode.linkedlist;

import java.util.Optional;

public class ReorderList {

    public static ListNode reorderList(ListNode head) {
        ListNode fastNode = head;
        ListNode slowNode = head;
        int midCount = 0;
        while (fastNode != null) {
            fastNode = Optional.ofNullable(fastNode.next).map(node -> node.next).orElse(null);
            slowNode = slowNode.next;
            midCount++;
        }
        int count = 1;
        ListNode curNode = head;
        while (curNode != null && count < midCount) {
            curNode = curNode.next;
            count++;
        }
        curNode.next = null;
        ListNode nodesToBeReversed = slowNode;
        ListNode reversedNodes = null;
        while (nodesToBeReversed != null) {
            ListNode remainingNodes = nodesToBeReversed.next;
            nodesToBeReversed.next = reversedNodes;
            reversedNodes = nodesToBeReversed;
            nodesToBeReversed = remainingNodes;
        }
        ListNode headP = head;
        ListNode reverseP = reversedNodes;
        while (headP != null) {
            ListNode remainingNodesHead = headP.next;
            ListNode remainingNodesReverse = Optional.ofNullable(reverseP).map(node -> node.next).orElse(null);
            headP.next = reverseP;
            if (reverseP != null) {
                reverseP.next = remainingNodesHead;
            }
            headP = remainingNodesHead;
            reverseP = remainingNodesReverse;
        }
        return head;
    }

    public static void main(String[] args) {
        LinkedList list1 = new LinkedList();
        list1.addElements(new int[] { 1, 2, 3, 4, 5, 6, 7 });
        reorderList(list1.head);
    }
}
