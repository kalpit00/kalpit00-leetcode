// Last updated: 1/1/2027, 8:29:50 AM
1class Solution {
2    int timer = 1;
3    public int[] countVisitedNodes(List<Integer> edges) {
4        int n = edges.size();
5        List<List<Integer>> adj = new ArrayList<>();
6        for (int i = 0; i < n; i++) {
7            adj.add(new ArrayList<>());
8        }
9        for (int i = 0; i < n; i++) {
10            adj.get(i).add(edges.get(i));
11        }
12        List<List<Integer>> sccs = tarjan(n, adj);
13        int[] res = new int[n];
14        for (List<Integer> scc : sccs) {
15            if (scc.size() > 1) {
16                for (int u : scc) {
17                    res[u] = scc.size();
18                }
19            } 
20            else {
21                int u = scc.get(0); // root
22                res[u] = 1 + res[edges.get(u)];
23            }
24        }
25        return res;
26    }
27
28    private List<List<Integer>> tarjan(int n, List<List<Integer>> adj) {
29        int[] visited = new int[n]; // 0 = white, 1 = gray, 2 = black
30        int[] time = new int[n], low = new int[n];
31        boolean[] inStack = new boolean[n];
32        Deque<Integer> stack = new ArrayDeque<>();
33        List<List<Integer>> sccs = new ArrayList<>();
34        for (int i = 0; i < n; i++) {
35            if (visited[i] == 0) {
36                dfs(i, adj, visited, time, low, inStack, stack, sccs);
37            }
38        }
39        return sccs; // Reverse topological order
40    }
41
42    private void dfs(int node, List<List<Integer>> adj, int[] visited, 
43    int[] time, int[] low, boolean[] inStack, Deque<Integer> stack, List<List<Integer>> sccs) {
44        visited[node] = 1;
45        time[node] = low[node] = timer++;
46        stack.push(node);
47        inStack[node] = true;
48        for (int neighbor : adj.get(node)) {
49            if (visited[neighbor] == 0) {
50                dfs(neighbor, adj, visited, time, low, inStack, stack, sccs);
51                low[node] = Math.min(low[node], low[neighbor]);
52            } else if (inStack[neighbor]) { // gray -> gray and gray -> black
53                low[node] = Math.min(low[node], time[neighbor]);
54            }
55        }
56        visited[node] = 2;
57        if (low[node] == time[node]) {
58            List<Integer> scc = new ArrayList<>();
59            int curr = -1; // pop nodes from stack till node/root of SCC
60            while (curr != node) {
61                curr = stack.pop();
62                inStack[curr] = false;
63                scc.add(curr);
64            }
65            sccs.add(scc);
66        }
67    }
68}