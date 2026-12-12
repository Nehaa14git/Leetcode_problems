class Solution {
    public long maxProduct(int[] nums) {
        long max1 = 0, max2 = 0;

        for (int x : nums) {
            long a = Math.abs((long) x);

            if (a >= max1) {
                max2 = max1;
                max1 = a;
            } else if (a > max2) {
                max2 = a;
            }
        }

        return 100000L * max1 * max2;
    }
}