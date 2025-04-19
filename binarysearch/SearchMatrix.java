package neetcode.binarysearch;

public class SearchMatrix {

    public static boolean search(int[] nums, int target) {
        int l = 0;
        int r = nums.length - 1;
        int mid = 0;
        while (l <= r) {
            mid = l + (r - l) / 2;
            if (nums[mid] < target) {
                l = mid + 1;
            } else if (nums[mid] > target) {
                r = mid - 1;
            } else {
                return true;
            }
        }
        return false;
    }

    public static boolean searchMatrix(int[][] matrix, int target) {
        int length = matrix.length;
        if (length == 0) {
            return false;
        }
        int width = matrix[0].length - 1;
        length = length - 1;
        int[] suspect = null;
        if (matrix[0][width] >= target && matrix[0][0] <= target) {
            suspect = matrix[0];
        } else if (matrix[length][width] >= target && matrix[length][0] <= target) {
            suspect = matrix[length];
        } else {
            for (int i = 0; i < matrix.length - 1; i++) {
                if (matrix[i][width] >= target && matrix[i][0] <= target) {
                    suspect = matrix[i];
                    break;
                }
            }
        }
        return suspect != null ? search(suspect, target) : false;
    }

    public static void main(String[] args) {
        int[][] arr = new int[1][1];
        arr[0] = new int[] { 1 };
        System.out.println(searchMatrix(arr, 9));
    }
}
