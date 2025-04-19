package neetcode.binarysearch;

public class GuessGame {

    public static int guess(int num, int pick) {
        if (num > pick) {
            return -1;
        } else if (num < pick) {
            return 1;
        } else {
            return 0;
        }
    }

    public static int guessNumber(int n, int pick) {
        int l = 0;
        int r = n;
        while (l <= r) {
            int mid = l + (r - l) / 2;
            int guessResult = guess(mid, pick);
            if (guessResult == 1) {
                l = mid + 1;
            } else if (guessResult == -1) {
                r = mid - 1;
            } else {
                return mid;
            }
        }
        return 0;
    }

    public static void main(String[] args) {
        // System.out.println(guessNumber(10, 6));
        // System.out.println(guessNumber(1, 1));
        System.out.println(guessNumber(2, 1));


    }
}
