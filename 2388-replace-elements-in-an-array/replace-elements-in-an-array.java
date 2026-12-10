class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        final int MAXV = 1_000_000;
        int[] pos = new int[MAXV + 1];
        java.util.Arrays.fill(pos, -1);

        for (int i = 0; i < nums.length; i++) {
            pos[nums[i]] = i;
        }

        for (int[] op : operations) {
            int oldVal = op[0];
            int newVal = op[1];

            int idx = pos[oldVal];

            nums[idx] = newVal;
            pos[newVal] = idx;
            pos[oldVal] = -1;
        }

        return nums;
    }
}