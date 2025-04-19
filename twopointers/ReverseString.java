package neetcode.twopointers;

public class ReverseString {
    public static void main(String[] args) {
        char[] s = new char[] { 'H','a','n','n','a','h' };
        int leftPointer = 0;
        int rightPointer = s.length - 1;
        while (leftPointer < rightPointer) {
            char temp = s[rightPointer];
            s[rightPointer] = s[leftPointer];
            s[leftPointer] = temp;
            leftPointer++;
            rightPointer--;
        }
        System.out.println(s);
    }
}
