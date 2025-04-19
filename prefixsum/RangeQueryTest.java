package neetcode.prefixsum;

public class RangeQueryTest {

    public static void main(String[] args) {
        NumArray obj = new NumArray(new int[] { -4, -5 });
        // System.out.println(obj.sumRange(0, 0));
        System.out.println(obj.sumRange(1, 1));
    }
}

class NumArray {
    int[] prefixSum;

    public NumArray(int[] nums) {
        int[] temp = new int[nums.length];
        int sum = 0;
        for (int i = 0; i < nums.length; i++) {
            sum = sum + nums[i];
            temp[i] = sum;
        }
        prefixSum = temp;
    }

    public int sumRange(int left, int right) {
        if (left == 0) {
            return prefixSum[right]; 
        }
        return prefixSum[right] - prefixSum[left - 1];
    }
}
