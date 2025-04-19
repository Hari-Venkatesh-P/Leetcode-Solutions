package neetcode.binarysearch;

public class Search {

    public static int binarySearch(int[] nums, int target, int l, int r) {
        int mid = 0;
        while (l <= r) {
            mid = l + (r - l) / 2;
            if (nums[mid] < target) {
                l = mid + 1;
            } else if (nums[mid] > target) {
                r = mid - 1;
            } else {
                return mid;
            }
        }
        return -1;
    }

    public static int search(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] > nums[right]) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        int result = binarySearch(nums, target, 0, left - 1);
        if(result == -1) {
            result = binarySearch(nums, target, left, nums.length - 1);
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println(search(new int[]{4,5,6,7,0,1,2}, 0));
        System.out.println(search(new int[] {  1, 2, 4, 5,  6, 7, 0 }, 3));
        System.out.println(search(new int[]{1}, 0));
        System.out.println(search(new int[]{1,2,3,4,5,6}, 4));
    }
}
