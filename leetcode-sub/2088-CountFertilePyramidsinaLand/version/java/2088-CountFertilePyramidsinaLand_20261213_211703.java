// Last updated: 12/13/2026, 9:17:03 PM
1class Solution {
2    public int countPyramids(int[][] grid) {
3        int m = grid.length, n = grid[0].length, count = 0;
4        Integer[][] dp = new Integer[m][n];
5        for (int i = 0; i < m; i++) {
6            for (int j = 0; j < n; j++) {
7                if (grid[i][j] == 1) {
8                    count += dfs(i, j, grid, dp);
9                }
10            }
11        }
12        for (int i = 0; i < m / 2; i++) {
13            int[] temp = grid[i];
14            grid[i] = grid[m - 1 - i];
15            grid[m - 1 - i] = temp;
16        }
17        dp = new Integer[m][n];
18        for (int i = 0; i < m; i++) {
19            for (int j = 0; j < n; j++) {
20                if (grid[i][j] == 1) {
21                    count += dfs(i, j, grid, dp);
22                }
23            }
24        }
25        return count;
26    }
27
28    public int dfs(int i, int j, int[][] grid, Integer[][] dp) {
29        if (!isSafe(i + 1, j, grid) || !isSafe(i + 1, j - 1, grid) || !isSafe(i + 1, j + 1, grid)) {
30            return 0;
31        }
32
33        if (dp[i][j] != null) {
34            return dp[i][j];
35        }
36
37        return dp[i][j] = 1 + Math.min(dfs(i + 1, j + 1, grid, dp), dfs(i + 1, j - 1, grid, dp));
38    }
39
40    public boolean isSafe(int x, int y, int[][] grid) {
41        int m = grid.length, n = grid[0].length;
42        return x >= 0 && y >= 0 && x < m && y < n && grid[x][y] == 1;
43    }
44}