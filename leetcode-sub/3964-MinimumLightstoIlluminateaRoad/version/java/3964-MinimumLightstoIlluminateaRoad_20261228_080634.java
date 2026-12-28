// Last updated: 12/28/2026, 8:06:34 AM
1class Solution {
2    public int minLights(int[] lights) {
3        int n = lights.length;
4        int[] diff = new int[n + 1];
5        for (int i = 0; i < n; i++) {
6            int v = lights[i];
7            if (v > 0) {
8                diff[Math.max(0, i - v)] += 1;
9                diff[Math.min(n, i + v + 1)] -= 1;
10            }
11        }
12        diff[n] += 1;
13        int isLit = 0,
14            len = 0;
15        int ans = 0;
16        for (int i = 0; i <= n; i++) {
17            isLit += diff[i];
18
19            if (isLit > 0) {
20                ans += (len + 2) / 3;
21                len = 0;
22            } else {
23                len++;
24            }
25        }
26
27        return ans;
28    }
29}