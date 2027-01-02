// Last updated: 1/1/2027, 9:33:32 PM
1class Solution {
2    public int secondHighest(String s) {
3        char[] arr = s.toCharArray();
4        boolean[] visited = new boolean[10];
5        for (char c : arr) {
6            if (Character.isDigit(c)) {
7                visited[c - '0'] = true;
8            }
9        }
10        int count = 0;
11        for (int i = 9; i >= 0; i--) {
12            count += visited[i] ? 1 : 0;
13            if (count == 2) {
14                return i;
15            }
16        }
17        return -1;
18    }
19}