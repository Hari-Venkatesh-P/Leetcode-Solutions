package neetcode.twopointers;

public class TwoSum {

    public static int[] twoSum(int[] numbers, int target) {
        int leftPointer = 0;
        int endPointer = numbers.length - 1;
        while (leftPointer < endPointer) {
            int sum = numbers[leftPointer] +  numbers[endPointer];
            if(sum < target) {
                leftPointer++;
            } else if(sum > target) {
                endPointer--;
            } else {
                return new int[]{leftPointer + 1, endPointer + 1};
            }
        }
        return new int[]{};
    }

    public static void main(String[] args) {
        System.out.println(twoSum(new int[] { 2, 7, 11, 15 }, 9));
        // System.out.println(twoSum(new int[] { -1, 0 }, -1));
        // System.out.println(twoSum(new int[] { 5,25,75 }, 100));
        // System.out.println(twoSum(new int[] { 3, 24, 50, 79, 88, 150, 345 }, 200));
    }
}
