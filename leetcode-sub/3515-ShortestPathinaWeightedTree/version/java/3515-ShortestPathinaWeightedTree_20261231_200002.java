// Last updated: 12/31/2026, 8:00:02 PM
1class Solution {
2    int timer = 0;
3    public int[] treeQueries(int n, int[][] edges, int[][] queries) {
4        int m = 0, idx = 0;
5        for (int[] q : queries) {
6            m += q[0] == 2 ? 1 : 0;
7        }
8        List<List<int[]>> adj = new ArrayList<>();
9        for (int i = 0; i <= n; i++) {
10            adj.add(new ArrayList<>());
11        }
12        for (int[] edge : edges) {
13            int u = edge[0], v = edge[1], w = edge[2];
14            adj.get(u).add(new int[]{v, w});
15            adj.get(v).add(new int[]{u, w});
16        }
17        int[] d = new int[n + 1], f = new int[n + 1];
18        int[] pred = new int[n + 1], weight = new int[n + 1];
19        int[] dist = new int[n + 1], res = new int[m];
20        dfs(1, -1, 0, adj, pred, weight, dist, d, f);
21        FenwickTree bit = new FenwickTree(2 * n + 1);
22        for (int[] q : queries) {
23            int u = q[1];
24            if (q[0] == 1) {
25                int v = q[2], w = q[3];
26                int child = pred[u] == v ? u : v;
27                int delta = w - weight[child];
28                weight[child] = w;
29                bit.rangeUpdate(d[child], f[child], delta);
30            }
31            else {
32                res[idx++] = dist[u] + bit.query(d[u]);
33            }
34        }
35        return res;
36    }
37    private void dfs(int u, int parent, int sum, List<List<int[]>> adj,
38            int[] pred, int[] weight, int[] dist, int[] d, int[] f) {
39        pred[u] = parent;
40        dist[u] = sum;
41        d[u] = ++timer;
42        for (int[] edge : adj.get(u)) {
43            int v = edge[0], w = edge[1];
44            if (v == parent) continue;
45            weight[v] = w;
46            dfs(v, u, sum + w, adj, pred, weight, dist, d, f);
47        }
48        f[u] = ++timer;
49    }
50    class FenwickTree {
51        int[] tree;
52        int n;
53        public FenwickTree(int n) {
54            this.n = n;
55            this.tree = new int[n + 1];
56        }
57        public int query(int index) {
58            int sum = 0;
59            index++;
60            while (index > 0) {
61                sum += tree[index];
62                index -= index & (-index);
63            }
64            return sum;
65        }
66        public void update(int index, int val) {
67            index++;
68            while (index < tree.length) {
69                tree[index] += val;
70                index += index & (-index);
71            }
72        }
73        public void rangeUpdate(int left, int right, int val) {
74            update(left, val);
75            update(right + 1, -val);
76        }
77    }
78}