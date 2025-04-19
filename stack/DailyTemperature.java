package neetcode.stack;

import java.util.HashMap;
import java.util.Stack;

public class DailyTemperature {

    public static int[] dailyTemperatures(int[] temperatures) {
        // int[] result = new int[temperatures.length];
        // for (int i = 0; i < temperatures.length; i++) {
        // for (int j = i + 1; j < temperatures.length; j++) {
        // if(temperatures[i] < temperatures[j]) {
        // result[i] = j - i;
        // break;
        // }
        // }
        // }
        // return result;
        // for (int i : temperatures) {
        // }

        Stack<Integer> stack = new Stack<>();
        int[] result = new int[temperatures.length];
        int pointer = 0;
        while (pointer < temperatures.length) {
            if (stack.isEmpty()) {
                stack.push(pointer);
            } else {
                while (!stack.isEmpty() && temperatures[stack.peek()] < temperatures[pointer]) {
                    result[stack.peek()] = pointer - stack.peek();
                    stack.pop();
                }
                stack.push(pointer);
            }
            pointer++;
        }
        return result;

    }

    public static void main(String[] args) {
        dailyTemperatures(new int[] { 73, 74, 75, 71, 69, 72, 76, 73 });
    }
}
