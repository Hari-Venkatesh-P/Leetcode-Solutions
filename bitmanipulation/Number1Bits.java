package neetcode.bitmanipulation;

public class Number1Bits {


    public static int hammingWeight(int n) {
        int counter = 0;
        while (n > 1) {
            if(n % 2 == 1) {
                counter++; 
            }
            n = n / 2;
        }
        if(n % 2 == 1) {
            counter++; 
        }
        return counter;
    }

    public static void main(String[] args) {
        System.out.println(hammingWeight(1));
        System.out.println(hammingWeight(2));
        System.out.println(hammingWeight(3));
        System.out.println(hammingWeight(4));
        System.out.println(hammingWeight(5));
        System.out.println(hammingWeight(6));
        System.out.println(hammingWeight(7));
        System.out.println(hammingWeight(8));
        System.out.println(hammingWeight(9));
        System.out.println(hammingWeight(10));
    }
}
