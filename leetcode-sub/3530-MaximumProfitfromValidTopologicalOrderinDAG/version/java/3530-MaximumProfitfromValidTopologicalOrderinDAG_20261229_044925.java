// Last updated: 12/29/2026, 4:49:25 AM
1class Solution {
2    public int maxProfit(int n, int[][] edges, int[] score) {
3        int[] pre = new int[n], dp = new int[1 << n];
4        Arrays.fill(dp, Integer.MIN_VALUE);
5        dp[0] = 0;
6        for (int[] edge : edges) {
7            int u = edge[0], v = edge[1];
8            pre[v] |= (1 << u);
9        }
10        for (int mask = 0; mask < 1 << n; mask++) {
11            if (dp[mask] == Integer.MIN_VALUE) {
12                continue;
13            }
14            int pos = Integer.bitCount(mask) + 1;
15            for (int i = 0; i < n; i++) {
16                if ((mask & (1 << i)) == 0 &&
17                    (mask & pre[i]) == pre[i]) {
18                    int next = mask | (1 << i);
19                    dp[next] = Math.max(dp[next], dp[mask] + pos * score[i]);
20                }
21            }
22        }
23        return dp[(1 << n) - 1];
24    }
25}