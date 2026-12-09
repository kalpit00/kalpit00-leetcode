// Last updated: 12/8/2026, 8:56:56 PM
1class Solution {
2    public boolean matchReplacement(String s, String sub, char[][] mappings) {
3        boolean[][] map = new boolean[128][128];
4        for (char[] k : mappings) {
5            map[k[0]][k[1]] = true;
6        } // k[0] -> k[1] = true
7        char[] text = s.toCharArray(), pattern = sub.toCharArray();
8        int m = pattern.length, n = text.length;
9        label:
10        for (int i = 0; i <= n - m; i++) {
11            for (int j = 0; j < m; j++) {
12                char original = pattern[j], actual = text[i + j];
13                if (original != actual && !map[original][actual]) {
14                    continue label;
15                }
16            }
17            return true;
18        }
19        return false;
20    }
21}