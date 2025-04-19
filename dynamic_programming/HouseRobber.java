package neetcode.dynamic_programming;

public class HouseRobber {

    public static int rob(int[] nums) {
        int prev = 0;
        int cur = 0;
        for (int house : nums) {
            int temp = Math.max(house + prev, cur);
            prev = cur;
            cur = temp;
        }
        return cur;
    }

    public static void main(String[] args) {
        // System.out.println(rob(new int[] { 1, 2, 3, 1 }));
        // System.out.println(rob(new int[] { 2, 7, 9, 3, 1 }));
        System.out.println(rob(new int[] { 2, 1, 1, 2 }));

    }
}
