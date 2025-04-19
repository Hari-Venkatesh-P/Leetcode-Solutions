package neetcode.intervals;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class MergeIntervals {

    public static int[][] merge(int[][] intervals) {
        List<int[]> result = new ArrayList<>();
        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);
        for (int i = 0; i < intervals.length; i++) {
            if (i == 0) {
                result.add(intervals[0]);
                continue;
            }
            int[] prev = result.get(result.size() - 1);
            int[] current = intervals[i];
            boolean isMerging = prev[1] >= current[0];
            if (isMerging) {
                result.remove(result.size() - 1);
                result.add(new int[] { Math.min(prev[0], current[0]), Math.max(prev[1], current[1]) });
            } else {
                result.add(current);
            }
        }
        return result.toArray(new int[result.size()][]);
    }

    public static void main(String[] args) {
        // int[][] intervals = new int[][] { { 1, 3 }, {2, 6}, {8, 10}, {15, 18} };
        // int[][] intervals = new int[][] { { 1, 4 }, {0, 0} };
        int[][] intervals = new int[][] { { 1, 4 }, { 0, 2 }, { 3, 5 } };
        merge(intervals);
    }
}
