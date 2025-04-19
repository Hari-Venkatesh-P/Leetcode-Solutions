package neetcode.slidingwindow;
import java.util.HashSet;

public class LongestSubstring {
    public static int lengthOfLongestSubstring(String s) {
        HashSet<Character> set = new HashSet<>();
        char[] cArray = s.toCharArray();
        int result = 0;
        int counter = 0;
        for (int i = 0; i < cArray.length; i++) {
            while (set.contains(cArray[i])) {
                set.remove(cArray[counter]);
                counter++;
            }
            set.add(cArray[i]);
            result = Math.max(result, set.size());
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println(lengthOfLongestSubstring("pwwkew"));
    }

}
