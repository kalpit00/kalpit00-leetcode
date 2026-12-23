// Last updated: 12/22/2026, 10:43:22 PM
1class Solution {
2    public long appealSum(String s) {
3        int last[] = new int[26];
4        long res = 0;
5        for (int i = 0; i < s.length(); ++i) {
6            last[s.charAt(i) - 'a'] = i + 1;
7            for (int j: last)
8                res += j;
9        }
10        return res;
11    }
12}