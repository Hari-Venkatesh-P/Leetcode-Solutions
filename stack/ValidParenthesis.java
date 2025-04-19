package neetcode.stack;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ValidParenthesis {

    public static boolean isValid(String s) {
        char[] sArray = s.toCharArray();
        Map<Character, Character> map = new HashMap<>();
        map.put(')', '(');
        map.put( '}', '{');
        map.put(']', '[');
        if(sArray.length == 0) {
            return true;
        }
        if(Arrays.asList(')','}', ']').indexOf(sArray[0]) != -1) {
            return false;
        }
        List<Character> stack = new ArrayList<>();
        stack.add(sArray[0]);
        for (int i = 1; i < sArray.length; i++) {
            if(Arrays.asList('(','{', '[').indexOf(sArray[i]) != -1) {
                stack.add(sArray[i]);
            } else {
                if(stack.size() == 0) {
                    return false;
                } else if(map.get(sArray[i]) == stack.get(stack.size() - 1)) {
                    stack.remove(stack.size() - 1);
                } else {
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }

    public static void main(String[] args) {
        System.out.println(isValid("(){}}{"));
    }
}
