package neetcode.arrayshashing;

public class MissingPositive {

    public static int firstMissingPositive(int[] nums) {
        int largest = 0;
        int smallest = Integer.MAX_VALUE;
        for (int i : nums) {
            if(i > 0) {
                if(i < smallest) {
                    smallest = i;
                }
                if(largest > 0 ) {
                    return smallest + 1;
                }else if(i > largest) {
                    largest = i;
                }
            }
        }
        return largest + 1;
    }

    public static void main(String[] args) {
        // firstMissingPositive(new int[] { 1, 2, 0 });
        // firstMissingPositive(new int[] { 3,4,-1,1 });
        firstMissingPositive(new int[] { 7,8,9,11,12 });

        
    }
}
