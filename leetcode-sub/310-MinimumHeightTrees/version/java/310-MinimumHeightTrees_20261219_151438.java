// Last updated: 12/19/2026, 3:14:38 PM
1class Solution {
2    public List<Long> mergeAdjacent(int[] nums) {
3        List<Long> res = new ArrayList<>();
4        for (int num : nums) {
5            long count = num;
6            while (!res.isEmpty() && res.get(res.size() - 1) == count) {
7                count += res.remove(res.size() - 1);
8            }
9            res.add(count);
10        }
11        return res;
12    }
13}