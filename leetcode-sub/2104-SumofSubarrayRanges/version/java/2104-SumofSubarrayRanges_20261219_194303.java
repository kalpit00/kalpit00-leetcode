// Last updated: 12/19/2026, 7:43:03 PM
1class Solution {
2    public long subArrayRanges(int[] nums) {
3        int n = nums.length;
4        long sum = 0;
5        int[][] greater = helper(nums, true), smaller = helper(nums, false);
6        int[] NGE = greater[0], PGE = greater[1], NSE = smaller[0], PSE = smaller[1];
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
20            while (top != -1 && (isGreater ? nums[stack[top]] < nums[i] : nums[stack[top]] > nums[i])) {
21                int t = stack[top--];
22                NE[t] = i;
23            }
24            if (top != -1) {
25                PE[i] = stack[top];
26            }
27            stack[++top] = i;
28        }
29        return new int[][] {NE, PE};
30    }
31}