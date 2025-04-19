package neetcode.arrayshashing;

public class ProductExceptSelf {

    // public static int[] productExceptSelf(int[] nums) {
    // int length = nums.length;
    // int[] result = new int[length];
    // int sum = 1;
    // int j = 0;
    // for (int i = 0; i < length; i++) {
    // while(j < length) {
    // if(i == j) {
    // j++;
    // continue;
    // }
    // sum = sum * nums[j];
    // j++;
    // }
    // result[i] = sum;
    // sum = 1;
    // j = 0;
    // }
    // return result;
    // }

    public static int[] productExceptSelf(int[] nums) {
        int length = nums.length;
        int[] result = new int[length];
        result[0] = 1;
        for (int i = 1; i < length; i++) {
            result[i] = result[i - 1] * nums[i - 1];
        }
        int suffix = 1;
        for (int i = length - 1 ; i >= 0; i--) {
            result[i] = suffix * result[i];
            suffix = suffix * nums[i];
        }
        return result;
    }

    public static void main(String[] args) {
        productExceptSelf(new int[] {1, 2, 3, 4});
        // 48,24,12,8
    }
}
