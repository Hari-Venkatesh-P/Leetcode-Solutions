package neetcode.stack;

import java.util.Stack;


public class BaseBallGame {
    public static int calPoints(String[] operations) {
        Stack<Integer> stack = new Stack<>(); // Stores indices
        for (String string : operations) {
            if(string.equals("+")) {
                int num1 = stack.pop();
                int num2 = stack.pop();
                stack.push(num2);
                stack.push(num1);
                stack.push(num1 + num2);
                
            } else if (string.equals("D")) {
                stack.push((stack.peek() * 2));
            } else if (string.equals("C")) {
                stack.pop();
            } else {
                stack.push(Integer.parseInt(string));
            }
        }
        int sum = 0;
        for (int num : stack) {
            sum += num;
        }
        return sum;
    }

    public static void main(String[] args) {
        String[] operations = { "5","-2","4","C","D","9","+","+" };
        System.out.println(calPoints(operations));
    }
}
