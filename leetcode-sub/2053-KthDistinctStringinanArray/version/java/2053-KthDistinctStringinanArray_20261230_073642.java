// Last updated: 12/30/2026, 7:36:42 AM
1class Solution {
2    public String kthDistinct(String[] arr, int k) {
3        Map<String, Integer> map = new HashMap<>();
4        for (String s : arr) {
5            map.put(s, map.getOrDefault(s, 0) + 1);
6        }
7        if (map.size() < k) {
8            return "";
9        }
10        for (String s : arr) {
11            k -= map.get(s) == 1 ? 1 : 0;
12            if (k == 0) {
13                return s;
14            }
15        }
16        return "";
17    }
18}