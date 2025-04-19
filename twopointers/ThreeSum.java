package neetcode.twopointers;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;

public class ThreeSum {

    public static List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        HashSet<List<Integer>> set = new HashSet<>();
        for (int i = 0; i < nums.length; i ++) {
            int leftPointer = i + 1;
            int endPointer = nums.length - 1;
            while (leftPointer < endPointer) {
                int sum = nums[leftPointer] + nums[endPointer] + nums[i];
                if (sum < 0) {
                    leftPointer++;
                } else if (sum > 0) {
                    endPointer--;
                } else {
                    set.add(Arrays.asList(nums[leftPointer], nums[endPointer], nums[i]));
                    leftPointer++;
                    endPointer--;
                }
            }
        }
        return new ArrayList<>(set);
    }

    public static void main(String[] args) {
        System.out.println(threeSum(new int[] { -1, 0, 1, 2, -1, -4 }));
    }
}
