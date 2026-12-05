// Last updated: 12/4/2026, 10:31:40 PM
1class Solution {
2    public String resultingString(String s) {
3        StringBuilder st = new StringBuilder();
4        for (char c : s.toCharArray()) {
5            if (st.length() > 0) {
6                int d = Math.abs(st.charAt(st.length() - 1) - c);
7                if (d == 1 || d == 25) {
8                    st.deleteCharAt(st.length() - 1);
9                    continue;
10                }
11            }
12            st.append(c);
13        }
14        return st.toString();
15    }
16}