// Last updated: 12/12/2026, 8:19:12 PM
1class Solution {
2    public String replaceDigits(String s) {
3        char[] arr = s.toCharArray();
4        int n = arr.length;
5        for (int i = 1; i < n; i += 2) {
6            arr[i] += arr[i - 1] - '0';
7        }
8        return new String(arr);
9    }
10}