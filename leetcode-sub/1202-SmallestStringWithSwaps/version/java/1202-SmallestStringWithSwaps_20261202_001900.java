// Last updated: 12/2/2026, 12:19:00 AM
1class Solution {
2    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
3        int n = s.length();
4        if (s == null || n == 0) {
5            return null;
6        }
7        DSU dsu = new DSU(n); // each index of string is a node : 0 to len - 1
8        for (List<Integer> pair : pairs) {
9// idea is to union all swappable indices into the same connected component            
10            int u = pair.get(0), v = pair.get(1);
11            dsu.union(u, v);
12        }
13// now, for each parent, we want a pQueue of all characters in its connected comp
14        Map<Integer, PriorityQueue<Character>> map = new HashMap<>();
15        char[] ch = s.toCharArray(); // charArray is faster than s.charAt(i)
16        for (int i = 0; i < n; i++) {
17            int parent = dsu.findParent(i); // find parent of index "i"
18            map.putIfAbsent(parent, new PriorityQueue<>());
19            map.get(parent).offer(ch[i]);
20// offer ith character to it's parent's p queue.
21        }
22        StringBuilder sb = new StringBuilder();
23        for (int i = 0; i < n; i++) {
24            int parent = dsu.findParent(i);
25            sb.append(map.get(parent).poll());
26// all chars in pq will be sorted since pq, so just poll smallest one!
27        }
28        return sb.toString();
29    }
30    public class DSU {
31        int[] parent;
32        int[] size;
33        public DSU (int n) {
34            parent = new int[n];
35            size = new int[n];
36            for (int i = 0; i < n; i++) {
37                parent[i] = i;
38                size[i] = 1;
39            }
40        }
41        public int findParent(int node) {
42            if (node == parent[node]) {
43                return node;
44            }
45            return parent[node] = findParent(parent[node]);
46        }
47        public void union(int u, int v) {
48            int pu = findParent(u), pv = findParent(v);
49            if (pu == pv) {
50                return;
51            }
52            if (size[pu] < size[pv]) {
53                parent[pu] = pv;
54                size[pv] += size[pu];
55            }
56            else {
57                parent[pv] = pu;
58                size[pu] += size[pv];
59            }
60        }
61    }
62}