// Last updated: 12/10/2026, 2:28:05 AM
1class Solution {
2    public int[] arrayChange(int[] nums, int[][] operations) {
3        int n = nums.length;
4        int[] map = new int[1000001];
5        for (int i = 0; i < n; i++) {
6            map[nums[i]] = i;
7        }
8        for (int[] op : operations) {
9            nums[map[op[0]]] = op[1];
10            map[op[1]] = map[op[0]];
11        }
12        return nums;
13    }
14}