// Last updated: 11/28/2026, 7:27:40 PM
1class Solution {
2    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
3        int m = requests.length;
4        DSU dsu = new DSU(n, restrictions);
5        boolean[] res = new boolean[m];
6        for (int i = 0; i < m; i++) {
7            int a = requests[i][0], b = requests[i][1];
8            res[i] = dsu.union(a, b);
9        }
10        return res;
11    }
12
13    class DSU {
14        int componentCount;
15        int[] size, parent;
16        boolean[][] elements, restrictions;
17
18        public DSU(int n, int[][] res) {
19            size = new int[n];
20            parent = new int[n];
21            elements = new boolean[n][n];
22            restrictions = new boolean[n][n];
23            componentCount = n;
24            for (int i = 0; i < n; i++) {
25                size[i] = 1;
26                parent[i] = i;
27                elements[i][i] = true;
28            }
29            for (int[] r : res) {
30                restrictions[r[0]][r[1]] = true;
31                restrictions[r[1]][r[0]] = true;
32            }
33        }
34
35        public int findParent(int node) {
36            if (node == parent[node]) {
37                return node;
38            }
39            return parent[node] = findParent(parent[node]);
40        }
41
42        public boolean union(int u, int v) {
43            int pu = findParent(u), pv = findParent(v);
44            if (pu == pv) {
45                return true;
46            }
47            for (int i = 0; i < parent.length; i++) {
48                if (restrictions[pu][i] && elements[pv][i]) {
49                    return false;
50                }
51            }
52            if (size[pu] < size[pv]) {
53                int temp = pu;
54                pu = pv;
55                pv = temp;
56            }
57            parent[pv] = pu;
58            size[pu] += size[pv];
59            componentCount--;
60            for (int i = 0; i < parent.length; i++) {
61                elements[pu][i] |= elements[pv][i];
62                restrictions[pu][i] |= restrictions[pv][i];
63            }
64            return true;
65        }
66    }
67}