package neetcode.backtracking;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CombinationSumV2 {

    public static void generateCombinations(int index, int curSum, List<List<Integer>> list, List<Integer> curList,
            int[] candidates, int target) {

        if (index == candidates.length || curSum >= target) {
            if (curSum == target) {
                list.add(new ArrayList<>(curList));
            }
            return;
        }

        curList.add(candidates[index]);
        generateCombinations(index + 1, curSum + candidates[index], list, curList, candidates, target);

        while (index + 1 < candidates.length && candidates[index] == candidates[index + 1]) {
            index = index + 1;
        }

        curList.remove(curList.size() - 1);
        generateCombinations(index + 1, curSum, list, curList, candidates, target);
    }

    public static List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<List<Integer>> list = new ArrayList<>();
        generateCombinations(0, 0, list, new ArrayList<>(), candidates, target);
        return list;
    }

    public static void main(String[] args) {

        // System.out.println(combinationSum2(new int[]{2,5,2,1,2}, 5));
        System.out.println(combinationSum2(new int[] { 10, 1, 2, 7, 6, 1, 5 }, 8));

    }
}
