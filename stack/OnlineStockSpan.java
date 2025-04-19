package neetcode.stack;

import java.util.Stack;

public class OnlineStockSpan {
    // [28],[14],[28],[35],[46],[53],[66],[80],[87],[88]
    public static void main(String[] args) {
        StockSpanner stockSpanner = new StockSpanner();
        System.out.println(stockSpanner.next(28)); // return 1
        System.out.println(stockSpanner.next(14));  // return 1
        System.out.println(stockSpanner.next(28));  // return 1
        System.out.println(stockSpanner.next(35));  // return 2
        System.out.println(stockSpanner.next(53));  // return 1
        System.out.println(stockSpanner.next(66));  // return 4, because the last 4 prices (including today's price of 75) were less than or equal to today's price.
        System.out.println(stockSpanner.next(80));  // return 6
        System.out.println(stockSpanner.next(87));  // return 6
        System.out.println(stockSpanner.next(88));  // return 6
    }
}

class StockSpanner {

    Stack<int[]> stack = new Stack<>();

    public StockSpanner() {

    }

    public int next(int price) {
        if(stack.isEmpty()) {
            stack.push(new int[]{price, 1});
            return 1;
        }
        int result = 1;
        while (!stack.isEmpty() && stack.peek()[0] <= price) {
            result += stack.pop()[1];
        }

        stack.push(new int[]{price, result});
        return result;
    }
}