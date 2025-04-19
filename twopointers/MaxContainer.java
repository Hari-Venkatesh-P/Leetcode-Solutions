package neetcode.twopointers;

public class MaxContainer {

    public static int maxArea(int[] height) {
        int leftPointer = 0;
        int rightPointer = height.length - 1;
        int result = 0;
        while (leftPointer < rightPointer) {
            result = Math.max(result,
                    Math.min(height[leftPointer], height[rightPointer])
                            * Math.subtractExact(rightPointer, leftPointer));
            if (height[leftPointer] < height[rightPointer]) {
                leftPointer++;
            } else {
                rightPointer--;
            }
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println(maxArea(new int[] { 1, 8, 6, 2, 5, 4, 8, 3, 7 }));
    }
}
