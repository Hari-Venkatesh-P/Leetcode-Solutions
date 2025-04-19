package neetcode.backtracking;

import java.util.ArrayList;
import java.util.List;

public class Subsets {

    public static void generateSubsets(int counter, int[] nums, List<List<Integer>> result, List<Integer> curList) {
        if (counter == nums.length) {
            result.add(new ArrayList<>(curList));
            return;
        }
        curList.add(nums[counter]);
        generateSubsets(counter + 1, nums, result, curList);

        curList.remove(curList.size() - 1);
        generateSubsets(counter + 1, nums, result, curList);
    }

    public static List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> list = new ArrayList<>();
        generateSubsets(0, nums, list, new ArrayList<Integer>());
        return list;
    }

    public static void main(String[] args) {
        System.out.println(subsets(new int[] { 1, 2, 3 }));
    }
}
