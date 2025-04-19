package neetcode.twopointers;

public class ValidPalindromeTwo {

    public static boolean validPalindrome(String s) {
        char[] sArray = s.toCharArray();
        int startPointer = 0;
        int endPointer = s.length() - 1;
        while (startPointer < endPointer) {
            if (sArray[startPointer] != sArray[endPointer]) {

                return isPalindrome(sArray, startPointer + 1, endPointer)
                        || isPalindrome(sArray, startPointer, endPointer - 1);
            }
            startPointer++;
            endPointer--;
        }
        return true;
    }

    private static boolean isPalindrome(char[] sArray, int left, int right) {
        while (left < right) {
            if (sArray[left] != sArray[right]) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println(validPalindrome("aba"));
        System.out.println(validPalindrome("abca"));
        System.out.println(validPalindrome("abc"));
        System.out.println(validPalindrome("deeee"));

    }
}
