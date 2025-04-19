package neetcode.twopointers;

public class RotateArray {

    public static int[] reverseArray(int[] nums, int l, int r) {
        while (l < r) {
            int temp = nums[l];
            nums[l] = nums[r];
            nums[r] = temp;
            l++;
            r--;
        }
        return nums;
    }

    public static void rotate(int[] nums, int k) {
        k = k % nums.length;
        reverseArray(nums, 0, nums.length - 1);
        reverseArray(nums, 0, k - 1);
        reverseArray(nums, k, nums.length - 1);
    }

    public static void main(String[] args) {
        rotate(new int[] { 1, 2, 3, 4, 5, 6, 7 }, 3);
    }
}
