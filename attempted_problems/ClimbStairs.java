package neetcode.attempted_problems;

import java.util.ArrayList;
import java.util.List;

public class ClimbStairs {

    public static void generateStepPairs(int n, int counter, List<Integer> curList, List<List<Integer>> result) {
        if (n <= counter) {
            if (n == counter) {
                result.add(new ArrayList<>(curList));
            }
            return;
        }
        curList.add(1);
        generateStepPairs(n, counter + 1, curList, result);
        curList.remove(curList.size() - 1);

        curList.add(2);
        generateStepPairs(n, counter + 2, curList, result);
        curList.remove(curList.size() - 1);
    }

    public static int climbStairs(int n) {
        List<List<Integer>> result = new ArrayList<>();
        generateStepPairs(n, 0, new ArrayList<>(), result);
        System.out.println(result);
        return result.size();
    }

    public static void main(String[] args) {
        System.out.println(climbStairs(3));
    }
}
