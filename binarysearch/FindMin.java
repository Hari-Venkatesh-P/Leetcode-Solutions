package neetcode.binarysearch;

public class FindMin {

    public static int findMin(int[] nums) {
        int left = 0;
        int right = nums.length - 1;
        int minimun = Integer.MAX_VALUE;
        while (left <= right) {
            if (nums[left] < nums[right]) {
                return Math.min(minimun, nums[left]);
            }
            int mid = left + (right - left) / 2;
            minimun = Math.min(minimun, nums[mid]);
            if (nums[mid] >= nums[left]) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return minimun;
    }

    public static void main(String[] args) {
        // findMin(new int[]{3,4,5,1,2});

        // findMin(new int[]{4,5,6,7,0,1,2});
        // findMin(new int[] { 5, 1, 2, 3, 4 });
        // findMin(new int[] { 11,13,15,17 });
        findMin(new int[] { 4,5,1,2,3 });

    }
}
