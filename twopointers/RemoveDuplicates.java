package neetcode.twopointers;

public class RemoveDuplicates {

    public static int removeDuplicates(int[] nums) {
        int holdingPointer = 0;
        int scanningPointer = 1;
        while (scanningPointer < nums.length) {
            if (nums[scanningPointer] != nums[holdingPointer]) {
                holdingPointer++;
                nums[holdingPointer] = nums[scanningPointer];
            }
            scanningPointer++;
        }
        return holdingPointer+1;
    }

    public static void main(String[] args) {
        System.out.println(removeDuplicates(new int[] { 0,0,1,1,1,2,2,3,3,4 }));
    }
}
