// Last updated: 12/7/2026, 11:47:27 PM
1class Solution {
2    public int minimumAverageDifference(int[] arr) {
3        int n = arr.length, res = 0;
4        long min = Long.MAX_VALUE;
5        long[] pre = new long[n], suf = new long[n];
6        pre[0] = arr[0];
7        suf[n - 1] = arr[n - 1];
8        for (int i = 1; i < n; i++) {
9            pre[i] = pre[i - 1] + arr[i];
10        }
11        for (int i = n - 2; i >= 0; i--) {
12            suf[i] = suf[i + 1] + arr[i];
13        }
14        for (int i = 0; i < n; i++) {
15            long sufAvg = i == n - 1 ? 0 : suf[i + 1] / (n - i - 1);
16            long preAvg = pre[i] / (i + 1);
17            long diff = Math.abs(preAvg - sufAvg);
18            if (diff < min) {
19                min = diff;
20                res = i;
21            }
22        }
23        return res;
24    }
25}