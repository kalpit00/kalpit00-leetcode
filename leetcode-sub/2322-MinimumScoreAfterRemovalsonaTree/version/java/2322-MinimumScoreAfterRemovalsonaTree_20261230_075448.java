// Last updated: 12/30/2026, 7:54:48 AM
1class Solution {
2    int timer = 0;
3    public int minimumScore(int[] nums, int[][] edges) {
4        int n = nums.length;
5        List<List<Integer>> adj = new ArrayList<>();
6        for (int i = 0; i < n; i++) {
7            adj.add(new ArrayList<>());
8        }
9        for (int[] edge : edges) {
10            int u = edge[0], v = edge[1];
11            adj.get(u).add(v);
12            adj.get(v).add(u);
13        }
14        int[] d = new int[n], f = new int[n], xor = new int[n];
15        dfs(0, -1, adj, nums, xor, d, f);
16        int total = xor[0], res = Integer.MAX_VALUE;
17        for (int u = 1; u < n; u++) {
18            for (int v = u + 1; v < n; v++) {
19                int x, y, z;
20                if (d[u] < d[v] && f[v] < f[u]) { // u is ancestor of v
21                    x = xor[v];
22                    y = xor[u] ^ xor[v];
23                    z = total ^ xor[u];
24                }
25                else if (d[v] < d[u] && f[u] < f[v]) { // v is ancestor of u
26                    x = xor[u];
27                    y = xor[v] ^ xor[u];
28                    z = total ^ xor[v];
29                }
30                else { // Disjoint subtrees
31                    x = xor[u];
32                    y = xor[v];
33                    z = total ^ xor[u] ^ xor[v];
34                }
35                int max = Math.max(x, Math.max(y, z));
36                int min = Math.min(x, Math.min(y, z));
37                res = Math.min(res, max - min);
38            }
39        }
40        return res;
41    }
42
43    private void dfs(int u, int parent, List<List<Integer>> adj,
44            int[] nums, int[] xor, int[] d, int[] f) {
45        d[u] = ++timer; // discovery time
46        xor[u] = nums[u];
47        for (int v : adj.get(u)) {
48            if (v == parent) {
49                continue;
50            }
51            dfs(v, u, adj, nums, xor, d, f);
52            xor[u] ^= xor[v];
53        }
54        f[u] = ++timer; // finishing time
55    }
56}