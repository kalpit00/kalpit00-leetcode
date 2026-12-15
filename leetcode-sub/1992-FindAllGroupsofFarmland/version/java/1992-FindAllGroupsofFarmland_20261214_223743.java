// Last updated: 12/14/2026, 10:37:43 PM
1class Solution {    
2    public int[][] findFarmland(int[][] land) {
3        int m = land.length, n = land[0].length;
4        List<int[]> res = new ArrayList<>();
5        for (int i = 0; i < m; i++) {
6            for (int j = 0; j < n; j++) {
7                if (land[i][j] == 1) {
8                    int[] bottomRight = new int[]{i, j};
9                    dfs(i, j, land, bottomRight, m, n);
10                    res.add(new int[]{i, j, bottomRight[0], bottomRight[1]});
11                }
12            }
13        }
14        return res.toArray(new int[0][]);
15    }
16    
17    private void dfs(int r, int c, int[][] land,
18    int[] bottomRight, int m, int n) {
19        if (r < 0 || r >= m || c < 0 || c >= n || land[r][c] == 0) {
20            return;
21        }
22        land[r][c] = 0;
23        bottomRight[0] = Math.max(bottomRight[0], r);
24        bottomRight[1] = Math.max(bottomRight[1], c);
25        dfs(r, c + 1, land, bottomRight, m, n); // Go right
26        dfs(r + 1, c, land, bottomRight, m, n); // Go down
27    }
28}
29