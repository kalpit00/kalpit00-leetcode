// Last updated: 12/29/2026, 5:38:32 PM
1class Solution {
2    public List<Integer> eventualSafeNodes(int[][] graph) {
3        int n = graph.length;
4        List<Integer> res = new ArrayList<>();
5        int[] visited = new int[n]; // 0 = white, 1 = grey, 2 = black
6        for (int i = 0; i < n; i++) {
7            if (visited[i] == 0) {
8                dfs(i, visited, graph);
9            }
10            if (visited[i] == 2) res.add(i);
11        }
12        return res;
13    }
14    private boolean dfs(int u, int[] visited, int[][] graph) {
15        visited[u] = 1; // gray
16        for (int v : graph[u]) {
17            if (visited[v] == 1) { // gray -> gray, BACK edge == cycle
18                return false;
19            }
20            else if (visited[v] == 0) {
21                if (!dfs(v, visited, graph)) {
22                    return false;
23                }
24            }
25        }
26        visited[u] = 2; // black
27        return true;
28    }
29}