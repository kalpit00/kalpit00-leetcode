// Last updated: 12/25/2026, 9:31:20 PM
1class Solution {
2    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
3        List<Integer> res = new ArrayList<>();
4        boolean[] visited = new boolean[101];
5        for (int bulb : bulbs) {
6            visited[bulb] = !visited[bulb];
7        }
8        for (int i = 1; i <= 100; i++) {
9            if (visited[i]) {
10                res.add(i);
11            }
12        }
13        return res;
14    }
15}