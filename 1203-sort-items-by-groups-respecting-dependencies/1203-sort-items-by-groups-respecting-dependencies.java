import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        // Assign each ungrouped item a unique group id.
        int[] grp = new int[n];
        int G = m;
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                grp[i] = G++;
            } else {
                grp[i] = group[i];
            }
        }

        // Item graph and group graph.
        List<List<Integer>> adjItem = new ArrayList<>();
        for (int i = 0; i < n; i++) adjItem.add(new ArrayList<>());
        List<List<Integer>> adjGroup = new ArrayList<>();
        for (int g = 0; g < G; g++) adjGroup.add(new ArrayList<>());

        int[] indegItem = new int[n];
        int[] indegGroup = new int[G];

        for (int i = 0; i < n; i++) {
            for (int before : beforeItems.get(i)) {
                // Dependency: before -> i
                adjItem.get(before).add(i);
                indegItem[i]++;

                int gb = grp[before];
                int gi = grp[i];
                if (gb != gi) {
                    adjGroup.get(gb).add(gi);
                    indegGroup[gi]++;
                }
            }
        }

        // Topological sort of items.
        int[] itemOrder = new int[n];
        int itemCount = 0;

        Deque<Integer> q = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            if (indegItem[i] == 0) q.offer(i);
        }

        while (!q.isEmpty()) {
            int u = q.poll();
            itemOrder[itemCount++] = u;

            for (int v : adjItem.get(u)) {
                if (--indegItem[v] == 0) {
                    q.offer(v);
                }
            }
        }

        if (itemCount != n) return new int[0];

        // Topological sort of groups.
        int[] groupOrder = new int[G];
        int groupCount = 0;

        for (int g = 0; g < G; g++) {
            if (indegGroup[g] == 0) q.offer(g);
        }

        while (!q.isEmpty()) {
            int g = q.poll();
            groupOrder[groupCount++] = g;

            for (int h : adjGroup.get(g)) {
                if (--indegGroup[h] == 0) {
                    q.offer(h);
                }
            }
        }

        if (groupCount != G) return new int[0];

        // Collect items per group, in item-topological order.
        List<List<Integer>> itemsByGroup = new ArrayList<>();
        for (int g = 0; g < G; g++) itemsByGroup.add(new ArrayList<>());

        for (int idx = 0; idx < n; idx++) {
            int u = itemOrder[idx];
            itemsByGroup.get(grp[u]).add(u);
        }

        // Output groups in group-topological order.
        int[] ans = new int[n];
        int pos = 0;

        for (int idx = 0; idx < G; idx++) {
            int g = groupOrder[idx];
            for (int u : itemsByGroup.get(g)) {
                ans[pos++] = u;
            }
        }

        return ans;
    }
}