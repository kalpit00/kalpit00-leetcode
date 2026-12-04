// Last updated: 12/3/2026, 10:36:58 PM
1class Solution {
2    public int firstMatchingIndex(String s) {
3        char[] arr = s.toCharArray();
4        int n = arr.length;
5        for (int i = 0; i <= n/2; i++) {
6            if (arr[i] == arr[n - i - 1]) {
7                return i;
8            }
9        }
10        return -1;
11    }
12}