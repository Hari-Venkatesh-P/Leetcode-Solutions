package neetcode.slidingwindow;

public class MinimumSizeSubArraySum {
    public static int minSubArrayLen(int target, int[] nums) {
       int windowStartPointer = 0;
       int windowEndPointer = 0;
       int result = Integer.MAX_VALUE;
       int sum = 0;
       while (windowEndPointer < nums.length) {
            sum = sum + nums[windowEndPointer];
            while (sum >= target) {
                result = Math.min(result, windowEndPointer - windowStartPointer + 1);
                sum = sum - nums[windowStartPointer];
                windowStartPointer++;
            }
            windowEndPointer++;
       }
       return result == Integer.MAX_VALUE ? 0 : result;
    }

    public static void main(String[] args) {
        System.out.println(minSubArrayLen(7, new int[] { 2, 1, 5, 2, 3, 2 }));
    }
}
