// Last updated: 12/8/2026, 8:54:39 PM
1class Solution {
2    public boolean matchReplacement(String s, String sub, char[][] mappings) {
3        int n = s.length(), m = sub.length();
4        long[] mask = new long[62];
5        for (int i = 0; i < 62; i++) {
6            mask[i] = 1L << i;
7        }
8        for (char[] p : mappings) {
9            mask[id(p[0])] |= 1L << id(p[1]);
10        }
11        for (int i = 0; i < n - m + 1; i++) {
12            for (int j = 0; j < m; j++) {
13                if ((mask[id(sub.charAt(j))] & (1L << id(s.charAt(i + j))))
14                == 0) break;
15                if (j == m - 1) {
16                    return true;
17                }
18            }
19        }
20        return false;
21    }
22    private int id(char c) {
23        if ('0' <= c && c <= '9') {
24            return c - '0';
25        }
26        if ('A' <= c && c <= 'Z') {
27            return c - 'A' + 10;
28        }
29        return c - 'a' + 36;
30    }
31}