// Last updated: 12/11/2026, 1:30:18 AM
1class Solution {
2
3    public boolean canMakeSubsequence(String s, String t) {
4        int n = s.length(),
5            m = t.length();
6        if (n > m) {
7            return false;
8        }
9
10        int a = -1;
11        int b = -1;
12
13        for (int i = 0; i < n; i++) {
14            char ch = s.charAt(i);
15            while (b + 1 < m && t.charAt(b + 1) != ch) {
16                b++;
17            }
18            b = Math.min(a + 1, b + 1);
19
20            while (a + 1 < m && t.charAt(a + 1) != ch) {
21                a++;
22            }
23            a++;
24
25            if (b >= m) {
26                return false;
27            }
28        }
29
30        return true;
31    }
32}