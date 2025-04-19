package neetcode.twopointers;

public class ValidPalindrome {

    public static boolean isPalindrome(String s) {
        s = s.toLowerCase().replaceAll("[^a-zA-Z0-9]", "");
        int leftPointer = 0;
        int rightPointer = s.length() - 1;
        char[] cArray = s.toCharArray();
        while (leftPointer < rightPointer) {
            if(cArray[leftPointer] != cArray[rightPointer]) {
                return false;
            }
            leftPointer++;
            rightPointer--;
        }
        return true;
    }

    public static void main(String[] args) {
        // System.out.println(isPalindrome("race a car"));
        System.out.println(isPalindrome("race a car"));
        // System.out.println(isPalindrome("0P"));
        // System.out.println(isPalindrome("......a....."));
    }
}
