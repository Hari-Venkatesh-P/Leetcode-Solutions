package neetcode.arrayshashing;

import java.util.HashMap;
import java.util.Map;

public class TwoSum {

    // public static int[] twoSum(int[] nums, int target) {
    //     for (int i = 0; i < nums.length; i++) {
    //         for (int j = i + 1; j < nums.length; j++) {
    //             if(nums[i] + nums[j] == target) {
    //                 return new int[]{i,j};
    //             }
    //         }
    //     }
    //     return new int[]{0,0};
    // }


    public static int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> remainders = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            remainders.put(nums[i], i);
        }
        for (int i = 0; i < nums.length; i++) {
            int remainder = target - nums[i];
            if(remainders.containsKey(remainder) && remainders.get(remainder) != i) {
                return new int[]{i, remainders.get(remainder)};
            }
        }
        return new int[]{};
    }

    public static void main(String[] args) {
        System.out.println(twoSum(new int[] {2,7,11,15}, 6));
    }
}
