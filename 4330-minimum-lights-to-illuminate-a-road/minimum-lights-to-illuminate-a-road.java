class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];

        // Mark coverage from existing working bulbs.
        for (int i = 0; i < n; i++) {
            int v = lights[i];
            if (v == 0) continue;

            int L = Math.max(0, i - v);
            int R = Math.min(n - 1, i + v);

            diff[L]++;
            diff[R + 1]--;
        }

        boolean[] covered = new boolean[n];
        int active = 0;
        for (int i = 0; i < n; i++) {
            active += diff[i];
            covered[i] = active > 0;
        }

        int ans = 0;
        int coveredUntil = -1;

        // Greedy: for the leftmost uncovered position i,
        // place a bulb at i + 1 (covers i .. i + 2), as far right as possible.
        for (int i = 0; i < n; i++) {
            if (covered[i] || i <= coveredUntil) continue;

            ans++;
            coveredUntil = Math.min(n - 1, i + 2);
        }

        return ans;
    }
}