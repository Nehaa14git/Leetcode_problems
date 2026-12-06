import java.util.*;

class Solution {
    public int[][] validArrangement(int[][] pairs) {
        int m = pairs.length;

        // Adjacency: node -> list of edge indices
        Map<Integer, List<Integer>> adj = new HashMap<>();
        Map<Integer, Integer> indeg = new HashMap<>();
        Map<Integer, Integer> outdeg = new HashMap<>();

        for (int i = 0; i < m; i++) {
            int u = pairs[i][0];
            int v = pairs[i][1];

            adj.computeIfAbsent(u, k -> new ArrayList<>()).add(i);
            outdeg.merge(u, 1, Integer::sum);
            indeg.merge(v, 1, Integer::sum);
        }

        // Find the start node of the Eulerian trail.
        int start = pairs[0][0];
        for (Map.Entry<Integer, Integer> e : outdeg.entrySet()) {
            int node = e.getKey();
            int out = e.getValue();
            int in = indeg.getOrDefault(node, 0);
            if (out - in == 1) {
                start = node;
                break;
            }
        }

        // Iterative Hierholzer's algorithm
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(start);

        List<Integer> path = new ArrayList<>(m + 1);

        while (!stack.isEmpty()) {
            int u = stack.peek();
            List<Integer> edges = adj.get(u);

            if (edges != null && !edges.isEmpty()) {
                int edgeIdx = edges.remove(edges.size() - 1);
                int v = pairs[edgeIdx][1];
                stack.push(v);
            } else {
                path.add(u);
                stack.pop();
            }
        }

        Collections.reverse(path);

        // Convert node path into the list of pairs
        int[][] ans = new int[m][2];
        for (int i = 0; i < m; i++) {
            ans[i][0] = path.get(i);
            ans[i][1] = path.get(i + 1);
        }

        return ans;
    }
}