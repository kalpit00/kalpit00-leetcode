// Last updated: 12/16/2026, 9:57:41 PM
1class Solution {
2    public int longestArithmetic(int[] nums) {
3        int n = nums.length;
4        int[] left = new int[n];
5        int[] right = new int[n];
6        left[0] = 1;
7        left[1] = 2;
8        right[n - 1] = 1;
9        right[n - 2] = 2;
10
11        for (int i = 2; i < n; i++) {
12            left[i] = nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]
13                    ? left[i - 1] + 1 : 2;
14        }
15        for (int i = n - 3; i >= 0; i--) {
16            right[i] = nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1]
17                    ? right[i + 1] + 1 : 2;
18        }
19
20        int ans = 0;
21        for (int i = 0; i < n; i++) {
22            if (i > 0) ans = Math.max(ans, left[i - 1] + 1);
23            if (i < n - 1) ans = Math.max(ans, right[i + 1] + 1);
24            if (i == 0 || i == n - 1) continue;
25
26            int gap = nums[i + 1] - nums[i - 1];
27            if (gap % 2 != 0) continue;
28
29            int d = gap / 2;
30            int len = 3;
31            if (i > 1 && nums[i - 1] - nums[i - 2] == d) len += left[i - 1] - 1;
32            if (i < n - 2 && nums[i + 2] - nums[i + 1] == d) len += right[i + 1] - 1;
33            ans = Math.max(ans, len);
34        }
35        return ans;
36    }
37}