import java.util.*;

class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        if (n <= 2) return n;

        long[] diff = new long[n - 1];
        for (int i = 0; i + 1 < n; i++) {
            diff[i] = (long) nums[i + 1] - nums[i];
        }

        // Build maximal constant runs of diff
        List<long[]> runs = new ArrayList<>(); // each: {value, start, end, len}
        for (int i = 0; i < diff.length; ) {
            int start = i;
            while (i + 1 < diff.length && diff[i + 1] == diff[start]) {
                i++;
            }
            runs.add(new long[]{diff[start], start, i, i - start + 1});
            i++;
        }

        int ans = 1;

        // Case 0: no replacement needed
        for (long[] r : runs) {
            ans = Math.max(ans, (int) r[3] + 1);
        }

        // Endpoint replacement: extend a run by one difference
        for (long[] r : runs) {
            int start = (int) r[1];
            int end   = (int) r[2];
            int len   = (int) r[3];
            if (start > 0 || end + 1 < diff.length) {
                ans = Math.max(ans, len + 2);
            }
        }

        // Interior replacement: affect two consecutive differences
        for (long[] r : runs) {
            long val = r[0];
            int start = (int) r[1];
            int end   = (int) r[2];
            int len   = (int) r[3];

            // Extend by two differences on the left
            if (start >= 2 &&
                diff[start - 2] + diff[start - 1] == 2L * val) {
                ans = Math.max(ans, len + 3);
            }

            // Extend by two differences on the right
            if (end + 2 < diff.length &&
                diff[end + 1] + diff[end + 2] == 2L * val) {
                ans = Math.max(ans, len + 3);
            }

            // Join two runs with the same value, separated by two differences
            int b = end;
            if (b + 3 < diff.length &&
                diff[b + 3] == val &&
                diff[b + 1] + diff[b + 2] == 2L * val) {

                int c = b + 3;
                while (c < diff.length && diff[c] == val) {
                    c++;
                }
                int rightLen = c - (b + 3);
                ans = Math.max(ans, len + rightLen + 3);
            }
        }

        return Math.min(ans, n);
    }
}