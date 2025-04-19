package neetcode.arrayshashing;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

public class MajorityElement {

    public static List<Integer> majorityElement(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        HashMap<Integer, Integer> map = new HashMap<>();
        int breakingCount = nums.length / 3;
        for (int i : nums) {
            int curCount = map.getOrDefault(i, 0) + 1;
            if(curCount > breakingCount && !set.contains(i)) {
                set.add(i);
            }
            map.put(i, curCount);
        }
        return new ArrayList<>(set);
    }

    public static void main(String[] args) {
        int[] nums = new int[]{3,2,3};
        System.out.println(majorityElement(nums));
    }
}
