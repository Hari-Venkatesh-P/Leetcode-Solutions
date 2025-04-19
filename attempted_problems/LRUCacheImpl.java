package neetcode.attempted_problems;

import java.util.HashMap;

public class LRUCacheImpl {

    public static void main(String[] args) {
        LRUCache lruCache = new LRUCache(10); // Initialize LRUCache with capacity 10
        // Perform operations
        lruCache.put(10, 13);
        lruCache.put(3, 17);
        lruCache.put(6, 11);
        lruCache.put(10, 5);
        lruCache.put(9, 10);
        System.out.println(lruCache.get(13)); // Expected: -1 (not found)
        lruCache.put(2, 19);
        System.out.println(lruCache.get(2)); // Expected: 19
        System.out.println(lruCache.get(3)); // Expected: 17
        lruCache.put(5, 25);
        System.out.println(lruCache.get(8)); // Expected: -1 (not found)
        lruCache.put(9, 22);
        lruCache.put(5, 5);
        lruCache.put(1, 30);
        System.out.println(lruCache.get(11)); // Expected: -1 (not found)
        lruCache.put(9, 12);
        System.out.println(lruCache.get(7)); // Expected: -1
        System.out.println(lruCache.get(5)); // Expected: 5
        System.out.println(lruCache.get(8)); // Expected: -1
        System.out.println(lruCache.get(9)); // Expected: 12
        lruCache.put(4, 30);
        lruCache.put(9, 3);
        System.out.println(lruCache.get(9)); // Expected: 3
        System.out.println(lruCache.get(10)); // Expected: 5
        System.out.println(lruCache.get(10)); // Expected: 5
        lruCache.put(6, 14);
        lruCache.put(3, 1);
        System.out.println(lruCache.get(3)); // Expected: 1
        lruCache.put(10, 11);
        System.out.println(lruCache.get(8)); // Expected: -1
        lruCache.put(2, 14);
        System.out.println(lruCache.get(1)); // Expected: 30
        System.out.println(lruCache.get(5)); // Expected: 5
        System.out.println(lruCache.get(4)); // Expected: 30
        lruCache.put(11, 4);
        lruCache.put(12, 24);
        lruCache.put(5, 18);
        System.out.println(lruCache.get(13)); // Expected: -1
        lruCache.put(7, 23);
        System.out.println(lruCache.get(8)); // Expected: -1
        System.out.println(lruCache.get(12)); // Expected: 24
        lruCache.put(3, 27);
        lruCache.put(2, 12);
        System.out.println(lruCache.get(5)); // Expected: 18
        lruCache.put(2, 9);
        lruCache.put(13, 4);
        lruCache.put(8, 18);
        lruCache.put(1, 7);
        System.out.println(lruCache.get(6)); // Expected: 14
        lruCache.put(9, 29);
        lruCache.put(8, 21);
        System.out.println(lruCache.get(5)); // Expected: 18
        lruCache.put(6, 30);
        lruCache.put(1, 12);
        System.out.println(lruCache.get(10)); // Expected: 11
        lruCache.put(4, 15);
        lruCache.put(7, 22);
        lruCache.put(11, 26);
        lruCache.put(8, 17);
        lruCache.put(9, 29);
        System.out.println(lruCache.get(5)); // Expected: 18
        lruCache.put(3, 4);
        lruCache.put(11, 30);
        System.out.println(lruCache.get(12)); // Expected: 24
        lruCache.put(4, 29);
        System.out.println(lruCache.get(3)); // Expected: 4
        System.out.println(lruCache.get(9)); // Expected: 29
        System.out.println(lruCache.get(6)); // Expected: 30
        lruCache.put(3, 4);
        System.out.println(lruCache.get(1)); // Expected: 12
        System.out.println(lruCache.get(10)); // Expected: 11
        System.out.println(lruCache.get(3)); // Expected: 4
        lruCache.put(10, 28);
        lruCache.put(1, 20);
        lruCache.put(11, 13);
        System.out.println(lruCache.get(3)); // Expected: 4
        lruCache.put(3, 12);
        lruCache.put(3, 8);
        lruCache.put(10, 9);
        lruCache.put(3, 26);
        System.out.println(lruCache.get(8)); // Expected: 17
        System.out.println(lruCache.get(7)); // Expected: 22
        System.out.println(lruCache.get(5)); // Expected: 18
        lruCache.put(13, 17);
        lruCache.put(2, 27);
        lruCache.put(11, 15);
        System.out.println(lruCache.get(12)); // Expected: 24
        lruCache.put(9, 19);
        lruCache.put(2, 15);
        lruCache.put(3, 16);
        System.out.println(lruCache.get(1)); // Expected: 20
        lruCache.put(12, 17);
        lruCache.put(9, 1);
        lruCache.put(6, 19);
        System.out.println(lruCache.get(4)); // Expected: 29
        System.out.println(lruCache.get(5)); // Expected: 18
        System.out.println(lruCache.get(5)); // Expected: 18
        lruCache.put(8, 1);
        lruCache.put(11, 7);
        lruCache.put(5, 2);
        lruCache.put(9, 28);
        System.out.println(lruCache.get(1)); // Expected: 20
        lruCache.put(2, 2);
        lruCache.put(7, 4);
        lruCache.put(4, 22);
        lruCache.put(7, 24);
        lruCache.put(9, 26);
        lruCache.put(13, 28);
        lruCache.put(11, 26);
    }
}

class ListNode {
    public int key;
    public int value;
    public ListNode next;

    public ListNode(int key, int value) {
        this.key = key;
        this.value = value;
    }

    public ListNode(int value, ListNode next) {
        this.value = value;
        this.next = next;
    }
}

class LRUCache {
    public HashMap<Integer, ListNode> cache;
    public ListNode head;
    public int capacity;

    public LRUCache(int capacity) {
        this.capacity = capacity;
        this.cache = new HashMap<Integer, ListNode>(capacity);
    }

    private void insertNode(ListNode node) {
        if (head == null) {
            head = node;
        } else {
            ListNode cur = head;
            while (cur.next != null) {
                cur = cur.next;
            }
            cur.next = node;
        }
    }

    private void deleteNode(int key) {
        ListNode cur = head;
        ListNode prev = null;
        while (cur != null) {
            if (cur.key == key) {
                break;
            }
            prev = cur;
            cur = cur.next;
        }
        if (prev != null) {
            prev.next = cur.next;
        } else {
            head = head.next;
        }
    }

    public int get(int key) {
        if (cache.containsKey(key)) {
            ListNode node = cache.get(key);
            deleteNode(key);
            insertNode(new ListNode(node.key, node.value));
            return node.value;
        }
        return -1;
    }

    public void put(int key, int value) {
        if (cache.containsKey(key)) {
            deleteNode(key);
            ListNode newNode = new ListNode(key, value);
            insertNode(newNode);
            cache.put(key, newNode);
        } else {
            ListNode node = new ListNode(key, value);
            insertNode(new ListNode(key, value));
            cache.put(key, node);
            if (cache.size() > capacity) {
                int keyTobeDeleted = head.key;
                deleteNode(keyTobeDeleted);
                cache.remove(keyTobeDeleted);
            }
        }
    }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */