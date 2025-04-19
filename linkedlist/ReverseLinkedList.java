package neetcode.linkedlist;

public class ReverseLinkedList {

    public static ListNode reverseLinkedList(ListNode head) {
        ListNode prev = null;
        ListNode cur = head;
        while (cur != null) {
            ListNode remaningNodes = cur.next;
            cur.next  = prev;
            prev = cur;
            cur = remaningNodes;
        }
        return prev;
    }
    public static void main(String[] args) {
        LinkedList list1 = new LinkedList();
        list1.addElements(new int[] { 1, 2, 3, 4, 5 });
        reverseLinkedList(list1.head);
    }
}
