// Last updated: 12/30/2026, 8:20:10 AM
1class Solution {
2    int timer = 0;
3    public int[] treeQueries(TreeNode root, int[] queries) {
4        int n = countNodes(root) + 1, m = queries.length;
5        int[] pre = new int[n], suf = new int[n], d = new int[n], f = new int[n], arr = new int[n], res = new int[m];
6        dfs(root, 0, d, f, arr);
7        for (int i = 1; i < n; i++) {
8            pre[i] = Math.max(pre[i - 1], arr[i - 1]);
9        }
10        for (int i = n - 2; i >= 0; i--) {
11            suf[i] = Math.max(suf[i + 1], arr[i]);
12        }
13        for (int i = 0; i < m; i++) {
14            int u = queries[i];
15            res[i] = Math.max(pre[d[u]], suf[f[u] + 1]);
16        }
17        return res;
18    }
19
20    private void dfs(TreeNode node, int depth, int[] d, int[] f, int[] arr) {
21        if (node == null) return;
22        d[node.val] = timer;
23        arr[timer++] = depth;
24        dfs(node.left, depth + 1, d, f, arr);
25        dfs(node.right, depth + 1, d, f, arr);
26        f[node.val] = timer - 1;
27    }
28
29    private int countNodes(TreeNode node) {
30        if (node == null) return 0;
31        return 1 + countNodes(node.left) + countNodes(node.right);
32    }
33}