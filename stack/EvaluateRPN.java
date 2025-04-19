package neetcode.stack;

import java.util.Arrays;
import java.util.List;
import java.util.Stack;

public class EvaluateRPN {

    public static int doCalc(String op1, String op2, String opr) {
        switch (opr) {
            case "+":
                return Integer.parseInt(op1) + Integer.parseInt(op2);
            case "-":
                return Integer.parseInt(op1) - Integer.parseInt(op2);
            case "*":
                return Integer.parseInt(op1) * Integer.parseInt(op2);
            case "/":
                return Integer.parseInt(op1) / Integer.parseInt(op2);
            default:
                return 0;
        }
    }

    public static int evalRPN(String[] tokens) {
        Stack<String> stack = new Stack<>();
        List<String> operators = Arrays.asList("+", "-", "*", "/");
        String num1 = "";
        String num2 = "";

        for (String string : tokens) {
            if (operators.indexOf(string) != -1) {
                num2 = stack.peek();
                stack.pop();
                num1 = stack.peek();
                stack.pop();
                stack.push(String.valueOf(doCalc(num1, num2, string)));
            } else {
                stack.push(string);
            }
        }
        return Integer.parseInt(stack.peek());
    }

    public static void main(String[] args) {
        System.out.println(evalRPN(new String[] {"10","6","9","3","+","-11","*","/","*","17","+","5","+"}));
    }
}
