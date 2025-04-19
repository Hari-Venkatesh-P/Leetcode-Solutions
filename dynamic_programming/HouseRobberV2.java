package neetcode.dynamic_programming;

public class HouseRobberV2 {

    public int rob(int[] nums) {
        int prev = 0;
        int res1 = 0;
        int res2 = 0;

        for (int i = 0; i < nums.length - 1; i++) {
            int house = nums[i];
            int temp = Math.max(house + prev, res1);
            prev = res1;
            res1 = temp;
        }

        prev = 0;
        for (int i = 1; i < nums.length; i++) {
            int house = nums[i];
            int temp = Math.max(house + prev, res2);
            prev = res2;
            res2 = temp;
        }

        return Math.max(res1, res2);
    }

    public static void main(String[] args) {
        
    }
}
