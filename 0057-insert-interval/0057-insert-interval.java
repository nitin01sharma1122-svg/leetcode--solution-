import java.util.*;

class Solution {
    public int[][] insert(int[][] intervals, int[] newInterval) {

        ArrayList<int[]> ans = new ArrayList<>();

        int minstart = newInterval[0];
        int maxend = newInterval[1];

        boolean added = false;

        for (int i = 0; i < intervals.length; i++) {

            // Case 1: Current interval is before newInterval
            if (intervals[i][1] < minstart) {
                ans.add(intervals[i]);
            }

            // Case 2: Current interval is after newInterval
            else if (intervals[i][0] > maxend) {

                if (!added) {
                    ans.add(new int[]{minstart, maxend});
                    added = true;
                }

                ans.add(intervals[i]);
            }

            // Case 3: Intervals overlap
            else {
                minstart = Math.min(minstart, intervals[i][0]);
                maxend = Math.max(maxend, intervals[i][1]);
            }
        }

        // Add merged interval if not already added
        if (!added) {
            ans.add(new int[]{minstart, maxend});
        }

        return ans.toArray(new int[ans.size()][]);
    }
}