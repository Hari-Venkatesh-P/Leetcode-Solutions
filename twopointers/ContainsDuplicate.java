package neetcode.twopointers;

import java.util.HashMap;

public class ContainsDuplicate {

    public static boolean containsNearbyDuplicate(int[] nums, int k) {
        HashMap<String, Integer> map = new HashMap<String, Integer>();
        for (int i = 0; i < nums.length; i++) {
            if (map.containsKey(String.valueOf(nums[i])) && i - map.get(String.valueOf(nums[i])) <= k) {
                return true;
            }
            map.put(String.valueOf(nums[i]), i);
        }
        return false;
    }

    public static void main(String[] args) {
        System.out.println(containsNearbyDuplicate(new int[] { 1, 2, 3, 1 }, 3));
    }
}
