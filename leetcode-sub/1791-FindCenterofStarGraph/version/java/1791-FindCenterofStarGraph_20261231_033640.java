// Last updated: 12/31/2026, 3:36:40 AM
1class Solution {
2    public int findCenter(int[][] edges) {
3        int n = edges.length + 1;
4        int[] degree = new int[n + 1];
5        for (int[] edge : edges) {
6            int u = edge[0], v = edge[1];
7            degree[u]++;
8            degree[v]++;
9            if (degree[u] > 1) return u;
10            if (degree[v] > 1) return v;
11        }
12        return 0;
13    }
14}