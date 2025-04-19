package neetcode.linkedlist;

import java.util.Optional;

public class RemoveNthNode {

    public static ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode fastPointer = head;
        ListNode slowPointer = head;
        ListNode prev = null;
        int counter = n;
        while (counter > 0) {
            fastPointer = Optional.ofNullable(fastPointer.next).orElse(null);
            counter--;
        }
        counter = n;
        while (fastPointer != null) {
            while (counter > 0 && fastPointer != null) {
                prev = slowPointer;
                slowPointer = Optional.ofNullable(slowPointer.next).orElse(null);
                fastPointer = Optional.ofNullable(fastPointer.next).orElse(null);
                counter--;
            }
            counter = n;
        }
        if(prev != null) {
            prev.next = slowPointer.next;
        } else {
            head = slowPointer.next;
        }
        return head;
    }

    public static void main(String[] args) {
        LinkedList list1 = new LinkedList();
        list1.addElements(new int[] {1, 2});
        removeNthFromEnd(list1.head, 1);
    }
}
