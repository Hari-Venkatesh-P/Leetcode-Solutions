package neetcode.bitmanipulation;

public class MissingNumber {

    public static int missingNumber(int[] nums) {
        int allxor = 0;
        int maxOr = 0;
        for (int i : nums) {
            allxor = i ^ allxor;
        }
        for (int i = 0; i <= nums.length; i++) {
            maxOr = maxOr ^ i;
        }
        return allxor ^ maxOr;
    }

    public static void main(String[] args) {
        System.out.println(missingNumber(new int[] { 0, 2 }));
    }
}
