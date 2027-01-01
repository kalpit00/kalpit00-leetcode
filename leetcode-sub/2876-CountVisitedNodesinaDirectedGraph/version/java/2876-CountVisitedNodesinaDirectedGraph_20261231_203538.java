// Last updated: 12/31/2026, 8:35:38 PM
1class Solution {
2    int timer = 0;
3    public int[] countVisitedNodes(List<Integer> edges) {
4        int n = edges.size();
5        int[] visited = new int[n], d = new int[n], res = new int[n];
6        for (int i = 0; i < n; i++) {
7            if (visited[i] == 0) {
8                dfs(i, edges, visited, d, res);
9            }
10        }
11        return res;
12    }
13    private int dfs(int u, List<Integer> edges, int[] visited, int[] d, int[] res) {
14        visited[u] = 1; // gray
15        d[u] = timer++;
16        int v = edges.get(u);
17        if (visited[v] == 0) {
18            int cycle = dfs(v, edges, visited, d, res);
19            if (cycle != -1) {
20                res[u] = timer - d[cycle];
21                visited[u] = 2; // black
22                return u == cycle ? -1 : cycle;
23            }
24        }
25        else if (visited[v] == 1) {
26            res[u] = timer - d[v];
27            visited[u] = 2; // black
28            return u == v ? -1 : v;
29        }
30        res[u] = res[v] + 1;
31        visited[u] = 2; // black
32        return -1;
33    }
34}