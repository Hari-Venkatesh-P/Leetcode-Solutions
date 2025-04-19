package neetcode.intervals;

import java.util.Arrays;

public class NonOverLappingIntervals {

    public static int eraseOverlapIntervals(int[][] intervals) {
        int remove = 0;
        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);
        int prevEnd = 0;
        for (int i = 0; i < intervals.length; i++) {
            int[] current = intervals[i];
            if (i == 0) {
                prevEnd = current[1];
                continue;
            }
            if (current[0] >= prevEnd) {
                prevEnd = current[1];
            } else {
                remove++;
                prevEnd = Math.min(prevEnd, current[1]);
            }
        }
        return remove;
    }

    public static void main(String[] args) {
        // int[][] intervals = new int[][] { { 1, 2 }, { 2, 3 }, { 3, 4 }, { 1, 3 } };

        // int[][] intervals = new int[][] { { 1, 2 }, { 1, 2 }, { 1, 2 } };

        int[][] intervals = new int[][] { { 1, 2 }, { 2, 3 } };

        eraseOverlapIntervals(intervals);
    }
}
