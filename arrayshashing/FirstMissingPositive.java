package neetcode.arrayshashing;

public class FirstMissingPositive {

    public static int firstMissingPositive(int[] nums) {
        int curHighest = Integer.MIN_VALUE;
        for (int i = 0; i < nums.length-2 ; i++) {
            if(nums[i] < 0) {
                continue;
            }
            if(curHighest < nums[i]) {
                curHighest = nums[i];
            }
        }
        return curHighest + 1;
    }

    public static void main(String[] args) {
        System.out.println(firstMissingPositive(new int[]{1,2,0}));
    }
}
