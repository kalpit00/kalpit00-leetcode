// Last updated: 12/16/2026, 12:57:25 AM
1class Solution {
2    public int longestSubarray(int[] nums) {
3        int n = nums.length;
4        if (n == 1) return 1;
5        int[] pre = new int[n], suf = new int[n];
6        pre[0] = 1;
7        suf[n - 1] = 1;
8        for (int i = 1; i < n; i++) {
9            pre[i] = nums[i] >= nums[i - 1] ? pre[i - 1] + 1 : 1;
10        }
11
12        for (int i = n - 2; i >= 0; i--) {
13            suf[i] = nums[i] <= nums[i + 1] ? suf[i + 1] + 1 : 1;
14        }
15        int max = Math.max(pre[n - 2] + 1, suf[1] + 1);
16        for (int i = 1; i < n - 1; i++) {
17            max = Math.max(pre[i] + 1, Math.max(max, suf[i] + 1));
18            if (nums[i - 1] <= nums[i + 1]) {
19                max = Math.max(1 + pre[i - 1] + suf[i + 1], max);
20            }
21        }
22        return max;
23    }
24}