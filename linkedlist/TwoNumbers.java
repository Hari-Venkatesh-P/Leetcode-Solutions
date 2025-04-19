package neetcode.linkedlist;

import java.util.Optional;

public class TwoNumbers {
        public static ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode resultList = null;
        ListNode resultCur = null;
        ListNode curNodeX = l1;
        ListNode curNodeY = l2;
        int valX = 0;
        int valY = 0;
        int carry = 0;
        int temp = 0;
        while(curNodeX != null || curNodeY != null || carry != 0) {
            valX = Optional.ofNullable(curNodeX).map(e -> e.value).orElse(0);
            valY = Optional.ofNullable(curNodeY).map(e -> e.value).orElse(0);
            temp = valX + valY + carry;
            if(resultList == null) {
                resultList = new ListNode(temp % 10, null);
                resultCur = resultList;
            } else {
                resultCur.next = new ListNode(temp % 10, null);
                resultCur = resultCur.next;
            }
            carry = temp / 10;
            curNodeX = Optional.ofNullable(curNodeX).map(e -> e.next).orElse(null);
            curNodeY = Optional.ofNullable(curNodeY).map(e -> e.next).orElse(null);
        }
        return resultList;
    }

    public static void main(String[] args) {
        LinkedList list1 = new LinkedList();
        list1.addElements(new int[] { 1, 2, 4 });
        LinkedList list2 = new LinkedList();
        list2.addElements(new int[] { 1, 3, 4 });
        addTwoNumbers(list1.head, list2.head);
    }
}
