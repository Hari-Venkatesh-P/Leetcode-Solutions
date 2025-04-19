package neetcode.bitmanipulation;

public class BinaryConversion {

    public static String binaryConversion(int num) {
        StringBuffer sb = new StringBuffer();
        while (num > 1) {
            sb.insert(0, num % 2);
            num = num / 2;
        }
        sb.insert(0, num);
        return sb.toString();
    }
    public static void main(String[] args) {
        System.out.println(binaryConversion(1));
        System.out.println(binaryConversion(2));
        System.out.println(binaryConversion(3));
        System.out.println(binaryConversion(4));
        System.out.println(binaryConversion(5));
        System.out.println(binaryConversion(6));
        System.out.println(binaryConversion(7));
        System.out.println(binaryConversion(8));
        System.out.println(binaryConversion(9));
        System.out.println(binaryConversion(10));

    }
}
