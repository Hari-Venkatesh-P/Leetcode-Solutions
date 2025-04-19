package neetcode.twopointers;

public class MergeSortedArray {

    public static void merge(int[] nums1, int m, int[] nums2, int n) {
        int frontP = m - 1;
        int num1P = nums1.length - 1;
        int num2P = n - 1;
        while (num2P >= 0 && frontP >= 0) {
            if(nums2[num2P] >= nums1[frontP]) {
                nums1[num1P] = nums2[num2P];
                num1P--;
                num2P--;
            } else {
                nums1[num1P] = nums1[frontP];
                nums1[frontP] = 0;
                frontP--;
                num1P--;
            }
        }
        while (num2P >= 0 ) {
            nums1[num1P] = nums2[num2P];
            num1P--;
            num2P--;
        }
    }

    public static void main(String[] args) {
        merge(new int[]{0},  0, new int[]{1}, 1);
    }
    
}
