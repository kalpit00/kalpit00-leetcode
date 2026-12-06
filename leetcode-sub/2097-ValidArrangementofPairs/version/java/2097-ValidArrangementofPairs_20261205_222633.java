// Last updated: 12/5/2026, 10:26:33 PM
1class Solution {
2    public int[][] validArrangement(int[][] pairs) {
3        Map<Integer, Queue<Integer>> adj = new HashMap<>();
4        Map<Integer, Integer> indegree = new HashMap<>();
5        for (int[] pair : pairs) {
6            int u = pair[0], v = pair[1];
7            adj.putIfAbsent(u, new LinkedList<>());
8            adj.get(u).offer(v);
9            indegree.put(u, indegree.getOrDefault(u, 0) + 1);
10            indegree.put(v, indegree.getOrDefault(v, 0) - 1);
11        }
12        int src = pairs[0][0], m = pairs.length;
13        for (Integer node : indegree.keySet()) {
14            if (indegree.get(node) == 1) {
15                src = node;
16                break;
17            }
18        }
19        List<int[]> res = new ArrayList<>();
20        dfs(adj, src, res);
21        Collections.reverse(res);
22        return res.toArray(new int[0][]);
23    }
24    private void dfs(Map<Integer, Queue<Integer>> adj, int node, 
25    List<int[]> res) {
26        Queue<Integer> neighbors = adj.get(node);
27        while (neighbors != null && !neighbors.isEmpty()) {
28            int next = neighbors.poll();
29            dfs(adj, next, res);
30            res.add(new int[]{node, next});
31        }
32    }
33}