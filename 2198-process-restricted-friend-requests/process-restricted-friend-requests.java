class Solution {
    private int[] parent, rank;

    private int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    private void unite(int a, int b) {
        a = find(a);
        b = find(b);
        if (a == b) return;
        if (rank[a] < rank[b]) {
            int t = a; a = b; b = t;
        }
        parent[b] = a;
        if (rank[a] == rank[b]) rank[a]++;
    }

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        parent = new int[n];
        rank = new int[n];
        for (int i = 0; i < n; i++) parent[i] = i;

        boolean[] ans = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {
            int u = requests[i][0], v = requests[i][1];
            int ru = find(u), rv = find(v);

            if (ru == rv) {
                ans[i] = true;
                continue;
            }

            boolean ok = true;

            for (int[] r : restrictions) {
                int a = find(r[0]);
                int b = find(r[1]);

                if ((a == ru && b == rv) || (a == rv && b == ru)) {
                    ok = false;
                    break;
                }
            }

            if (ok) {
                unite(ru, rv);
                ans[i] = true;
            } else {
                ans[i] = false;
            }
        }

        return ans;
    }
}