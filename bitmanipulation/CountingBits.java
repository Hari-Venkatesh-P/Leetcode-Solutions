package neetcode.bitmanipulation;

public class CountingBits {

    public static int hammingWeight(int n) {
        int counter = 0;
        while (n > 1) {
            if (n % 2 == 1) {
                counter++;
            }
            n = n / 2;
        }
        if (n % 2 == 1) {
            counter++;
        }
        return counter;
    }

    public int[] countBits(int n) {
        int[] result = new int[n];
        for (int i = 0; i <= n; i++) {
            result[i] = hammingWeight(i);
        }
        return result;
    }

    public static void main(String[] args) {

    }
}
