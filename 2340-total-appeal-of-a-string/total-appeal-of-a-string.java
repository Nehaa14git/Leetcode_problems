class Solution {
    public long appealSum(String s) {
        int n = s.length();
        int[] last = new int[26];
        java.util.Arrays.fill(last, -1);

        long ans = 0;

        for (int i = 0; i < n; i++) {
            int c = s.charAt(i) - 'a';

            // s[i] is the first occurrence of this character in a substring
            // when the left boundary is in (last[c], i].
            ans += 1L * (i - last[c]) * (n - i);

            last[c] = i;
        }

        return ans;
    }
}