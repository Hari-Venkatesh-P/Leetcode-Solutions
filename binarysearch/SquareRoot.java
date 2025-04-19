package neetcode.binarysearch;

public class SquareRoot {
    public static int mySqrt(int x) {
        if (x <= 1) {
            return x;
        }
        long counter = 1;
        while (true) {
            if(counter * counter <= x) {
                counter++;
            } else {
                counter--;
                break;
            }
        }
        return (int)counter;
    }

    public static void main(String[] args) {
        System.out.println(mySqrt(2147395600));
    }
}
