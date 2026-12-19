// Last updated: 12/18/2026, 8:33:07 PM
1class Solution {
2    public boolean isPrefixString(String s, String[] words) {
3        StringBuilder sb = new StringBuilder();
4        for (String word : words) {
5            sb.append(word);
6            if (s.equals(sb.toString())) {
7                return true;
8            }
9            if (s.indexOf(s.toString()) == -1) {
10                return false;
11            }
12        }
13        return false;
14    }
15}