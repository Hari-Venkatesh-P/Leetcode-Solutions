package neetcode.arrayshashing;

import java.util.HashMap;

public class SortColors {

    public static void sortColors(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int i : nums) {
            map.put(i, map.getOrDefault(i, 0) + 1);
        }
        int curIndex = 0;
        for (int i = 0; i < 3; i++) {
            int count = map.getOrDefault(i, 0);
            if(count > 0) {
                while (count > 0) {
                    nums[curIndex] = i;
                    count--;
                    curIndex++;
                }
            }
        }
        System.out.println(nums);
    }
    public static void main(String[] args) {
        sortColors(new int[]{2,0,2,1,1,0});
    }
}
