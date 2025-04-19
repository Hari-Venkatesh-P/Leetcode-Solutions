package neetcode.backtracking;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CombinationSum {

    public static void generateCombinations(int counter, int index, List<Integer> curList, List<List<Integer>> result,
            int target, int[] candidates) {
        if (counter >= target || index == candidates.length) {
            if (counter == target) {
                result.add(new ArrayList<>(curList));
            }
            return;
        }
        curList.add(candidates[index]);
        generateCombinations(counter + candidates[index], index, curList, result, target, candidates);

        curList.remove(curList.size() - 1);
        generateCombinations(counter, index + 1, curList, result, target, candidates);
    }

    public static List<List<Integer>> combinationSum(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<List<Integer>> list = new ArrayList<>();
        generateCombinations(0, 0, new ArrayList<>(), list, target, candidates);
        return list;
    }

    public static void main(String[] args) {
        System.out.println(combinationSum(new int[] { 2, 3, 6, 7 }, 7));
    }
}
