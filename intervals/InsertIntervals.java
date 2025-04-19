package neetcode.intervals;

import java.util.ArrayList;
import java.util.List;

public class InsertIntervals {

    public static int[][] insert(int[][] intervals, int[] newInterval) {

        List<int[]> intervalList = new ArrayList<>();
        int n = 0;

        // ADDING ALL INTERVALS BEFORE NEW INTERVALS
        while (intervals.length > 0 && n < intervals.length && intervals[n][1] < newInterval[0]) {
            intervalList.add(intervals[n]);
            n++;
        }

        boolean newIntervalAdded = false;
        // ADDING THE NEW INTERVAL IF IT DOESN'T OVERLAP NEXT INTERVAL.
        if (intervals.length > 0 && n < intervals.length && intervals[n][0] > newInterval[1]) {
            intervalList.add(newInterval);
            newIntervalAdded = true;
        }

        // OVERLAPPING INTERVAL
        if(!newIntervalAdded) {
            int start = newInterval[0];
            int end = newInterval[1];
            while (intervals.length > 0 && n < intervals.length && ((intervals[n][0] <= newInterval[1]) || (intervals[n][1] <= newInterval[1]))) {
                 start = Math.min(intervals[n][0], start);
                 end = Math.max(intervals[n][1], end);
                 n++;
            }
            intervalList.add(new int[]{start, end});
        }
       

        // ANY LEFTOVER INTERVALS AFTER PROCESSING OVERLAPPING INTERVAL
        while (intervals.length > 0 && n < intervals.length) {
            intervalList.add(intervals[n]);
            n++;
        }
        return intervalList.toArray(new int[intervalList.size()][]);
    }

    public static void main(String[] args) {
        // int[][] intervals = new int[][] { { 1, 3 }, { 6, 9 } };
        // int[] newInterval = new int[] { 2, 5 };
        // [[1,5],[6,9]]
        // int[][] intervals = new int[][] { { 1, 2 }, { 3, 5 }, { 6, 7 }, { 8, 10 }, {
        //         12, 16 } };
        // int[] newInterval = new int[] { 4, 8 };
        // [[1,2],[3,10],[12,16]]

        // int[][] intervals = new int[][] { { 3, 5 }, { 12, 15 } };
        // int[] newInterval = new int[] { 6, 6 };

        int[][] intervals = new int[][] { { 1, 5 } };
        int[] newInterval = new int[] { 6, 8 };

        insert(intervals, newInterval);
    }
}
