package neetcode.arrayshashing;

import java.util.Arrays;

public class LongestConsecutiveNumbers {

    public static int longestConsecutive(int[] nums) {
        Arrays.sort(nums);
        if (nums.length < 2) {
            return nums.length;
        }
        int result = 0;
        int curResult = 1;
        for (int i = 0; i < nums.length - 1; i++) {
            if (nums[i] == nums[i + 1]) {
                continue;
            }
            if ((nums[i + 1] - nums[i]) == 1) {
                curResult++;
            } else if ((nums[i + 1] - nums[i]) != 1) {
                result = Math.max(result, curResult);
                curResult = 1;
            }
        }
        return Math.max(result, curResult);
    }

    public static void main(String[] args) {
        int nums[] = new int[] {0,3,7,2,5,8,4,6,0,1};
        System.out.println(longestConsecutive(nums));
    }
}
