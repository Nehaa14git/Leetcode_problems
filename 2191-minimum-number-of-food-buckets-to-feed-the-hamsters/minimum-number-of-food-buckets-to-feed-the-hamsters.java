class Solution {
    public int minimumBuckets(String hamsters) {
        char[] h = hamsters.toCharArray();
        int n = h.length;
        int buckets = 0;

        for (int i = 0; i < n; i++) {
            if (h[i] != 'H') continue;

            // Already fed by a bucket on the left.
            if (i > 0 && h[i - 1] == 'B') continue;

            // Prefer placing the bucket on the right:
            // it can also feed a hamster at i + 2.
            if (i + 1 < n && h[i + 1] == '.') {
                h[i + 1] = 'B';
                buckets++;
            }
            // Otherwise, place it on the left if possible.
            else if (i > 0 && h[i - 1] == '.') {
                h[i - 1] = 'B';
                buckets++;
            }
            // No empty adjacent cell -> impossible.
            else {
                return -1;
            }
        }

        return buckets;
    }
}