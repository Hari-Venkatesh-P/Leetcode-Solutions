package neetcode.linkedlist;

import java.util.Optional;

public class LinkedList {
    public ListNode head;

    public void addElement(int element) {
        ListNode newNode = new ListNode(element, null);
        if (head != null) {
            ListNode temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newNode;
        } else {
            head = newNode;
        }
    }

    public void addElements(int[] elements) {
        for (int element : elements) {
            addElement(element);
        }
    }

    public void insertElement(int element) {
        ListNode newNode = new ListNode(element, null);
        if (head != null) {
            ListNode prev = head;
            ListNode cur = Optional.ofNullable(prev.next).orElse(null);
            boolean isInserted = false;
            while (cur != null && !isInserted) {
                if (cur.value <= element) {
                    isInserted = true;
                    newNode.next = cur;
                    prev.next = newNode;
                    isInserted = true;
                } else {
                    prev = prev.next;
                    cur = cur.next;
                }
            }
            if (!isInserted) {
                if (cur != null) {
                    cur.next = newNode;
                } else {
                    prev.next = newNode;
                }

            }
        } else {
            head = newNode;
        }
    }

    public void printElements() {
        ListNode temp = head;
        while (temp.next != null) {
            System.out.print(temp.value);
            temp = temp.next;
        }
        System.out.println(temp.value);
    }
}

class ListNode {
    int value;
    ListNode next;

    public ListNode(int value, ListNode next) {
        this.value = value;
        this.next = next;
    }

    public ListNode(int value) {
        this.value = value;
    }

}