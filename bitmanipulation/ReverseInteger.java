package neetcode.bitmanipulation;

public class ReverseInteger {

    public static int reverse(int x) {
        int copied = x;
        int result = 0;
        x = Math.abs(x);
    
        while (x != 0) {
            int digit = x % 10;
            if ((result > Integer.MAX_VALUE / 10) || (result < Integer.MIN_VALUE / 10)) {
                return 0; 
            }
            result = (result * 10) + digit;
            x /= 10;
        }
        
        return copied > 0 ? Math.abs(result) : -Math.abs(result);
    } 
    public static void main(String[] args) {
        System.out.println(reverse(1534236469));
    }
}
