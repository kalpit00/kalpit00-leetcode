// Last updated: 12/12/2026, 2:54:32 AM
1class Solution {
2    public long maxProduct(int[] nums) {
3        int max = 0, secondMax = 0;
4        for (int i : nums) {
5            int num = i < 0 ? -i : i;
6            if (num > max) {
7                secondMax = max;
8                max = num;
9            }
10            else if (num > secondMax) {
11                secondMax = num;
12            }
13        }
14        return 100000L * max * secondMax;
15    }
16}