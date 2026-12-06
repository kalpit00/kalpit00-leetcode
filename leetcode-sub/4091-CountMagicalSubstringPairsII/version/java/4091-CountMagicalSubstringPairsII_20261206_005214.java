// Last updated: 12/6/2026, 12:52:14 AM
1class Solution {
2    public long countMagicalPairs(String s) {
3        int n = s.length();
4        int[][] pre = new int[n][27], suf = new int[n][27];
5        int[] map = new int[26];
6        Arrays.fill(map, -1);
7        for (int i = 0; i < n; i++) {
8            map[s.charAt(i) - 'a'] = i;
9            int[] pos = new int[26];
10            int count = 0;
11            for (int x : map) {
12                if (x != -1) pos[count++] = x;
13            }
14            Arrays.sort(pos, 0, count);
15            for (int k = 0; k < count; k++) {
16                pre[i][k + 1] = pos[count - 1 - k] - (k + 1 < count ? pos[count - 2 - k] : -1);
17            }
18        }
19        Arrays.fill(map, n);
20        for (int i = n - 1; i >= 0; i--) {
21            map[s.charAt(i) - 'a'] = i;
22            int[] pos = new int[26];
23            int count = 0;
24            for (int x : map) {
25                if (x != n) pos[count++] = x;
26            }
27            Arrays.sort(pos, 0, count);
28            for (int k = 0; k < count; k++) {
29                suf[i][k + 1] = (k + 1 < count ? pos[k + 1] : n) - pos[k];
30            }
31        }
32        long res = 0;
33        for (int i = 0; i < n - 1; i++) {
34            for (int k = 1; k <= 26; k++) {
35                res += (long) pre[i][k] * suf[i + 1][k];
36            }
37        }
38        return res;
39    }
40}