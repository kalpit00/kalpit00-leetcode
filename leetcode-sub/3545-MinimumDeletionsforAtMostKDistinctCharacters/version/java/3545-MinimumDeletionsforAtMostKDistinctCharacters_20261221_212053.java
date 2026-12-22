// Last updated: 12/21/2026, 9:20:53 PM
1class Solution {
2    public int minDeletion(String s, int k) {
3        int[] cnt = new int[26];
4        for (int i = 0; i < s.length(); i++) {
5            cnt[s.charAt(i) - 'a']++;
6        }
7        Arrays.sort(cnt);
8        int sum = 0;
9        for (int i = 0; i < 26 - k; i++) {
10            sum += cnt[i];
11        }
12        return sum;
13    }
14}