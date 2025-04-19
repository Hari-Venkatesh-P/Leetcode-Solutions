package neetcode.stack;

import java.util.Stack;

public class DecodeString {

    public static String decodeString(String s) {
        StringBuffer sb = new StringBuffer();
        char[] sArray = s.toCharArray();
        Stack<String> stack = new Stack<>();
        int multiplier = 1;
        int repeat = 0;
        for (int i = 0; i < sArray.length; i++) {
            if (Character.isDigit(sArray[i]) || sArray[i] == '[' || Character.isAlphabetic(sArray[i])) {
                stack.push(String.valueOf(sArray[i]));
            } else {
                String curString = "";
                while (!stack.isEmpty() && !stack.peek().equals("[")) {
                    curString = stack.pop().concat(curString);
                }
                stack.pop();
                while (!stack.isEmpty() && stack.peek().matches("\\d+")) {
                    repeat = (Integer.parseInt(stack.pop()) * multiplier) + repeat;
                    multiplier = multiplier * 10;
                }
                curString = curString.repeat(repeat);
                if (stack.isEmpty()) {
                    sb.append(curString);
                } else {
                    stack.push(curString);
                }
                multiplier = 1;
                repeat = 0;
            }
        }
        for (String string : stack) {
            sb.append(string);
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        System.out.println(decodeString("100[leetcode]"));
    }
}
