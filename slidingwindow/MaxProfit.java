package neetcode.slidingwindow;

public class MaxProfit {

    public static int maxProfit(int[] prices) {
        int profit = 0;
        int windowStartPointer = 0;
        int windowEndPointer = 1;
        while (windowEndPointer < prices.length) {
            if (prices[windowEndPointer] > prices[windowStartPointer]) {
                profit = Math.max(profit, prices[windowEndPointer] - prices[windowStartPointer]);
            } else {
                windowStartPointer = windowEndPointer;
            }
            windowEndPointer++;
        }
        return profit;
    }

    public static void main(String[] args) {
        System.out.println(maxProfit(new int[] { 7, 1, 5, 3, 6, 11, 4, 0, 9 }));
    }
}
