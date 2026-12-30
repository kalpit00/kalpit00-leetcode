// Last updated: 12/30/2026, 7:33:06 AM
1class Solution {
2    public boolean circularArrayLoop(int[] nums) {
3        int n = nums.length;
4        int[] visited = new int[n];
5        for (int i = 0; i < n; i++) {
6            if (visited[i] == 0) {
7                if (dfs(i, visited, nums)) {
8                    return true;
9                }
10            }
11        }
12        return false;
13    }
14
15    private boolean dfs(int u, int[] visited, int[] nums) {
16        int n = nums.length;
17        visited[u] = 1; // gray
18        int v = (u + nums[u] % n + n) % n;
19        // Ignore self-loops and edges with different directions
20        if (u != v && (nums[u] > 0) == (nums[v] > 0)) {
21            if (visited[v] == 1) { // gray -> gray, BACK edge
22                return true;
23            }
24            else if (visited[v] == 0) {
25                if (dfs(v, visited, nums)) {
26                    return true;
27                }
28            }
29        }
30        visited[u] = 2; // black
31        return false;
32    }
33}