class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long A = a, B = b, C = c;

        long ab = lcm(A, B);
        long ac = lcm(A, C);
        long bc = lcm(B, C);
        long abc = lcm(ab, C);

        long lo = 1, hi = 2_000_000_000L;

        while (lo < hi) {
            long mid = lo + (hi - lo) / 2;

            long cnt = mid / A + mid / B + mid / C
                     - mid / ab - mid / ac - mid / bc
                     + mid / abc;

            if (cnt >= n) {
                hi = mid;
            } else {
                lo = mid + 1;
            }
        }

        return (int) lo;
    }

    private long gcd(long x, long y) {
        while (y != 0) {
            long t = x % y;
            x = y;
            y = t;
        }
        return x;
    }

    private long lcm(long x, long y) {
        return x / gcd(x, y) * y;
    }
}