// Last updated: 12/19/2026, 7:44:59 PM
1class Solution {
2    public long subArrayRanges(int[] nums) {
3        int n = nums.length;
4        long sum = 0;
5        int[][] g = helper(nums, true), s = helper(nums, false);
6        int[] NGE = g[0], PGE = g[1], NSE = s[0], PSE = s[1];
7        for (int i = 0; i < n; i++) {
8            int maxTimes = (NGE[i] - i) * (i - PGE[i]);
9            int minTimes = (NSE[i] - i) * (i - PSE[i]);
10            sum += (long) nums[i] * (maxTimes - minTimes);
11        }
12        return sum;
13    }
14    private int[][] helper(int[] nums, boolean isGreater) {
15        int n = nums.length, top = -1;
16        int[] stack = new int[n], NE = new int[n], PE = new int[n];
17        Arrays.fill(NE, n);
18        Arrays.fill(PE, -1);
19        for (int i = 0; i < n; i++) {
20            while (top != -1 && (isGreater ? nums[stack[top]] < nums[i] : 
21            nums[stack[top]] > nums[i])) {
22                int t = stack[top--];
23                NE[t] = i;
24            }
25            if (top != -1) {
26                PE[i] = stack[top];
27            }
28            stack[++top] = i;
29        }
30        return new int[][] {NE, PE};
31    }
32}