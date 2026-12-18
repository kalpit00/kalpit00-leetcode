// Last updated: 12/18/2026, 5:02:46 AM
1class Solution {
2
3    public long minimumCost(int[] nums, int[] cost, int k) {
4        int n = nums.length;
5        long[] s = new long[n + 1];
6        long[] c = new long[n + 1];
7        for (int i = 0; i < n; ++i) {
8            s[i + 1] = s[i] + nums[i];
9            c[i + 1] = c[i] + cost[i];
10        }
11
12        long[] f = new long[n + 1];
13        int[] q = new int[n + 1];
14        int head = 0,
15            tail = 0;
16        q[tail++] = 0;
17
18        for (int i = 1; i <= n; ++i) {
19            long slope = s[i] + k;
20            while (tail - head >= 2) {
21                int a = q[head],
22                    b = q[head + 1];
23                if (f[b] - f[a] <= slope * (c[b] - c[a])) {
24                    ++head;
25                } else {
26                    break;
27                }
28            }
29
30            int j = q[head];
31            f[i] = f[j] + s[i] * (c[i] - c[j]) + (long) k * (c[n] - c[j]);
32
33            while (tail - head >= 2) {
34                int a = q[tail - 2],
35                    b = q[tail - 1];
36                if (
37                    (f[b] - f[a]) * (c[i] - c[b]) >=
38                    (f[i] - f[b]) * (c[b] - c[a])
39                ) {
40                    --tail;
41                } else {
42                    break;
43                }
44            }
45            q[tail++] = i;
46        }
47        return f[n];
48    }
49}