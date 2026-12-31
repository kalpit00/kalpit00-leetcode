// Last updated: 12/31/2026, 3:37:18 AM
1class Solution {
2    public int findCenter(int[][] edges) {
3        int n = edges.length + 1;
4        int[] degree = new int[n + 1];
5        for (int[] edge : edges) {
6            int u = edge[0], v = edge[1];
7            degree[u]++;
8            degree[v]++;
9        }
10        for (int i = 1; i <= n; i++) {
11            if (degree[i] > 1) return i;
12        }
13        return 0;
14    }
15}