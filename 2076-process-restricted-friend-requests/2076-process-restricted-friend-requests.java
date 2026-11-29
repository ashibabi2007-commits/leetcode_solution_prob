class Solution {
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        UnionFind uf = new UnionFind(n);
        boolean[] ans = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {
            int u = requests[i][0];
            int v = requests[i][1];
            int ru = uf.find(u);
            int rv = uf.find(v);

            if (ru == rv) {
                ans[i] = true;
                continue;
            }

            boolean blocked = false;
            for (int[] res : restrictions) {
                int rx = uf.find(res[0]);
                int ry = uf.find(res[1]);

                if ((rx == ru && ry == rv) || (rx == rv && ry == ru)) {
                    blocked = true;
                    break;
                }
            }

            if (!blocked) {
                uf.union(ru, rv);
                ans[i] = true;
            } else {
                ans[i] = false;
            }
        }

        return ans;
    }

    private static class UnionFind {
        private final int[] parent;
        private final int[] rank;

        UnionFind(int n) {
            parent = new int[n];
            rank = new int[n];
            for (int i = 0; i < n; i++) {
                parent[i] = i;
            }
        }

        int find(int x) {
            if (parent[x] != x) {
                parent[x] = find(parent[x]);
            }
            return parent[x];
        }

        void union(int a, int b) {
            int ra = find(a);
            int rb = find(b);
            if (ra == rb) return;

            if (rank[ra] < rank[rb]) {
                parent[ra] = rb;
            } else if (rank[ra] > rank[rb]) {
                parent[rb] = ra;
            } else {
                parent[rb] = ra;
                rank[ra]++;
            }
        }
    }
}