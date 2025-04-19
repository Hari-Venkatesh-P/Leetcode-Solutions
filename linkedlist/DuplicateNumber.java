package neetcode.linkedlist;

import java.util.HashSet;

public class DuplicateNumber {

    public static int findDuplicate(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for (Integer element : nums) {
            if (set.contains(element)) {
                return element;
            }
            set.add(element);
        }
        return 0;
    }

    public static void main(String[] args) {
        System.out.println(findDuplicate(new int[] { 1, 3, 4, 2, 2 }));
        System.out.println(findDuplicate(new int[] { 3, 1, 3, 4, 2 }));
        System.out.println(findDuplicate(new int[] { 3, 3, 3, 3, 3 }));
    }
}
