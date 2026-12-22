class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
        }

        List<Integer> counts = new ArrayList<>();
        for (int f : freq) {
            if (f > 0) counts.add(f);
        }

        if (counts.size() <= k) return 0;

        Collections.sort(counts);

        int deletions = 0;
        int toRemove = counts.size() - k;
        for (int i = 0; i < toRemove; i++) {
            deletions += counts.get(i);
        }

        return deletions;
    }
}