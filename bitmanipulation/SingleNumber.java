package neetcode.bitmanipulation;

import java.util.HashSet;

public class SingleNumber {

    public static int singleNumber(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for (Integer num : nums) {
            if(set.contains(num)) {
                set.remove(num);
            } else {
                set.add(num);
            }
        }
        return set.stream().mapToInt(s -> s).toArray()[0];
    }

    public static void main(String[] args) {
        System.out.println(singleNumber(new int[]{2,2,1}));
        System.out.println(singleNumber(new int[]{4,1,2,1,2}));
        System.out.println(singleNumber(new int[]{1}));

    }
}
