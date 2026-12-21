// Last updated: 12/20/2026, 8:07:47 PM
1class Solution {
2
3    private int[][][][] f;
4
5    public boolean possiblyEquals(String s1, String s2) {
6        int m = s1.length(),
7            n = s2.length();
8        f = new int[m + 1][n + 1][2][1000];
9        for (int i = 0; i <= m; i++) {
10            for (int j = 0; j <= n; j++) {
11                for (int k = 0; k < 2; k++) {
12                    Arrays.fill(f[i][j][k], -1);
13                }
14            }
15        }
16        return dfs(0, 0, 0, 0, s1, s2);
17    }
18
19    private boolean dfs(
20        int i,
21        int j,
22        int which,
23        int rest,
24        String s1,
25        String s2
26    ) {
27        int m = s1.length(),
28            n = s2.length();
29
30        if (f[i][j][which][rest] != -1) {
31            return f[i][j][which][rest] == 1;
32        }
33
34        boolean result = false;
35
36        if (which == 0) {
37            if (j == n) {
38                result = i == m && rest == 0;
39            } else if (Character.isLetter(s2.charAt(j))) {
40                if (rest == 0 && i != m && Character.isLetter(s1.charAt(i))) {
41                    result =
42                        s1.charAt(i) == s2.charAt(j)
43                            ? dfs(i + 1, j + 1, 0, 0, s1, s2)
44                            : false;
45                } else {
46                    result =
47                        rest >= 1
48                            ? dfs(i, j + 1, 0, rest - 1, s1, s2)
49                            : dfs(i, j + 1, 1, 1, s1, s2);
50                }
51            } else {
52                int x = 0,
53                    k = j;
54                while (k < n && Character.isDigit(s2.charAt(k))) {
55                    x = x * 10 + (s2.charAt(k) - '0');
56                    if (
57                        (rest >= x && dfs(i, k + 1, 0, rest - x, s1, s2)) ||
58                        (rest < x && dfs(i, k + 1, 1, x - rest, s1, s2))
59                    ) {
60                        result = true;
61                        break;
62                    }
63                    k++;
64                }
65            }
66        } else {
67            if (i == m) {
68                result = j == n && rest == 0;
69            } else if (Character.isLetter(s1.charAt(i))) {
70                if (rest == 0 && j != n && Character.isLetter(s2.charAt(j))) {
71                    result =
72                        s1.charAt(i) == s2.charAt(j)
73                            ? dfs(i + 1, j + 1, 0, 0, s1, s2)
74                            : false;
75                } else {
76                    result =
77                        rest >= 1
78                            ? dfs(i + 1, j, 1, rest - 1, s1, s2)
79                            : dfs(i + 1, j, 0, 1, s1, s2);
80                }
81            } else {
82                int x = 0,
83                    k = i;
84                while (k < m && Character.isDigit(s1.charAt(k))) {
85                    x = x * 10 + (s1.charAt(k) - '0');
86                    if (
87                        (rest >= x && dfs(k + 1, j, 1, rest - x, s1, s2)) ||
88                        (rest < x && dfs(k + 1, j, 0, x - rest, s1, s2))
89                    ) {
90                        result = true;
91                        break;
92                    }
93                    k++;
94                }
95            }
96        }
97
98        f[i][j][which][rest] = result ? 1 : 0;
99        return result;
100    }
101}