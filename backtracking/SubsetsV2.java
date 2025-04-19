package neetcode.backtracking;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class SubsetsV2 {

    public static void generateSubsetsWithoutDuplicates(int counter, int[] nums, List<List<Integer>> result,
            List<Integer> curList) {
        if (counter == nums.length) {
            result.add(new ArrayList<>(curList));
            return;
        }
        curList.add(nums[counter]);
        generateSubsetsWithoutDuplicates(counter + 1, nums, result, curList);

        curList.remove(curList.size() - 1);

        while (counter + 1 < nums.length && nums[counter] == nums[counter + 1]) {
            counter = counter + 1;
        }

        generateSubsetsWithoutDuplicates(counter + 1, nums, result, curList);
    }

    public static List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> list = new ArrayList<>();
        generateSubsetsWithoutDuplicates(0, nums, list, new ArrayList<Integer>());
        return list;
    }

    public static void main(String[] args) {
        System.out.println(subsetsWithDup(new int[] { 1, 2, 2 }));
    }

}
