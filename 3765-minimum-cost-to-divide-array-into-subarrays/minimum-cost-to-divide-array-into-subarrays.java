
class Solution {

    public long minimumCost(int[] nums, int[] cost, int k) {

        int n = nums.length;

        long[] s = new long[n + 1];
        long[] c = new long[n + 1];

        for (int i = 0; i < n; i++) {
            s[i + 1] = s[i] + nums[i];
            c[i + 1] = c[i] + cost[i];
        }

        long INF = Long.MAX_VALUE;
        long[] prev = new long[n + 1];
        long[] curr = new long[n + 1];

        java.util.Arrays.fill(prev, INF);
        prev[0] = 0;

        long answer = INF;

        for (int g = 1; g <= n; g++) {

            java.util.Arrays.fill(curr, INF);

            long[] m = new long[n + 1];
            long[] b = new long[n + 1];

            int head = 0, tail = 0;

            for (int i = g; i <= n; i++) {

                int j = i - 1;

                if (prev[j] != INF) {

                    long newM = -c[j];
                    long newB = prev[j];

                    while (tail - head >= 2) {

                        long m1 = m[tail - 2];
                        long b1 = b[tail - 2];

                        long m2 = m[tail - 1];
                        long b2 = b[tail - 1];

                        if ((b2 - b1) * (m2 - newM)
                                >= (newB - b2) * (m1 - m2)) {
                            tail--;
                        } else {
                            break;
                        }
                    }

                    m[tail] = newM;
                    b[tail] = newB;
                    tail++;
                }

                long x = s[i] + (long) k * g;

                while (head + 1 < tail &&
                        m[head + 1] * x + b[head + 1]
                        <= m[head] * x + b[head]) {
                    head++;
                }

                if (head < tail) {
                    curr[i] = x * c[i]
                            + m[head] * x + b[head];
                }
            }

            answer = Math.min(answer, curr[n]);

            long[] temp = prev;
            prev = curr;
            curr = temp;
        }

        return answer;
    }
}
