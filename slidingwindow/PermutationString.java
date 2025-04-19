package neetcode.slidingwindow;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Optional;

public class PermutationString {

    public static String getSortedString(String s) {
        char[] x = s.toCharArray();
        Arrays.sort(x);
        return String.valueOf(x);
    }

    // public static boolean isPermutationString(String s1, String s2) {
    // if(s1.length() > s2.length()) {
    // return false;
    // }
    // int pointer = 0;
    // String targetString = getSortedString(s1);
    // StringBuffer sb = new StringBuffer();
    // while (pointer < s1.length()) {
    // sb.append(s2.charAt(pointer));
    // pointer++;
    // }
    // String sourceString = getSortedString(sb.toString());
    // if(sourceString.equals(targetString)) {
    // return true;
    // }
    // while(pointer < s2.length()) {
    // sb.deleteCharAt(0);
    // sb.append(s2.charAt(pointer));
    // sourceString = getSortedString(sb.toString());
    // if(sourceString.equals(targetString)) {
    // System.out.println(sourceString + " -> " + targetString);
    // return true;
    // }
    // pointer++;
    // }
    // return false;
    // }

    public static boolean isPermutationString(String s1, String s2) {
        // if (s1.length() > s2.length()) {
        //     return false;
        // }
        // int startPointer = 0;
        // int endPointer = s1.toCharArray().length;

        // HashMap<Character, Integer> hm1 = new HashMap<>();
        // HashMap<Character, Integer> hm2 = new HashMap<>();

        // for (Character c : s1.toCharArray()) {
        //     hm1.put(c, Optional.ofNullable(hm1.get(c)).orElse(0) + 1);
        // }

        // for (int i = 0; i < s1.toCharArray().length; i++) {
        //     hm2.put(s2.charAt(i), Optional.ofNullable(hm2.get(s2.charAt(i))).orElse(0) + 1);
        // }

        // if (hm1.equals(hm2)) {
        //     return true;
        // }

        // while (endPointer < s2.length()) {
        //     if (hm2.containsKey(s2.charAt(startPointer))) {
        //         int val = hm2.get(s2.charAt(startPointer));
        //         if (val == 1) {
        //             hm2.remove(s2.charAt(startPointer));
        //         } else {
        //             hm2.put(s2.charAt(startPointer), val - 1);
        //         }
        //     }
            
        //     hm2.put(s2.charAt(endPointer), Optional.ofNullable(hm2.get(s2.charAt(endPointer))).orElse(0) + 1);
        //     if (hm1.equals(hm2)) {
        //         return true;
        //     }
        //     endPointer++;
        //     startPointer++;
        // }
        
        HashMap<Character, Integer> sourceMap = new HashMap<>();
        for (Character ch : s1.toCharArray()) {
            sourceMap.put(ch, sourceMap.getOrDefault(ch, 0) + 1);
        }
        HashMap<Character, Integer> valueMap = new HashMap<>();
        for (int i = 0; i < s1.length(); i++) {
            valueMap.put(s2.charAt(i), valueMap.getOrDefault(s2.charAt(i), 0) + 1);
        }
        if(sourceMap.equals(valueMap)) {
            return true;
        }
        int windowStartPointer = 0;
        int windowEndPointer = s1.length();
        while (windowEndPointer < s2.length()) {
            if(valueMap.containsKey(s2.charAt(windowStartPointer))) {
                int curVal = valueMap.get(s2.charAt(windowStartPointer));
                if(curVal == 1) {
                    valueMap.remove(s2.charAt(windowStartPointer));
                } else {
                    valueMap.put(s2.charAt(windowStartPointer), curVal - 1);
                }
            }
            valueMap.put(s2.charAt(windowEndPointer), valueMap.getOrDefault(s2.charAt(windowEndPointer), 0) + 1);
            if(sourceMap.equals(valueMap)) {
                return true;
            }
            windowStartPointer++;
            windowEndPointer++;
        }
        return false;
    }

    public static void main(String[] args) {
        System.out.println(isPermutationString("ab", "eidboaoo"));
        // System.out.println(isPermutationString("abc", "cab"));
        // System.out.println(isPermutationString("abc", "defghijkl"));
        // System.out.println(isPermutationString("abcd", "abc"));
        // System.out.println(isPermutationString("aabb", "eidabbaooo"));
        // System.out.println(isPermutationString("a", "a"));
        // System.out.println(isPermutationString("a", "b"));
        // System.out.println(isPermutationString("abcdefgh", "zzzabcdefghzzz"));
    }
}
