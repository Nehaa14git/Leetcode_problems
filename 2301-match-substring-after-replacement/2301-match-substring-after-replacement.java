import java.util.*;

class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        // allowed[c] = set of characters c can become in one replacement
        Map<Character, Set<Character>> allowed = new HashMap<>();

        for (char[] p : mappings) {
            allowed.computeIfAbsent(p[0], k -> new HashSet<>()).add(p[1]);
        }

        int n = s.length(), m = sub.length();

        for (int start = 0; start + m <= n; start++) {
            boolean ok = true;

            for (int j = 0; j < m; j++) {
                char a = sub.charAt(j);
                char b = s.charAt(start + j);

                if (a == b) continue;

                Set<Character> set = allowed.get(a);
                if (set == null || !set.contains(b)) {
                    ok = false;
                    break;
                }
            }

            if (ok) return true;
        }

        return false;
    }
}