// Last updated: 12/24/2026, 8:19:31 PM
1class Solution {
2    public int flipLights(int n, int presses) {
3        if (presses == 0) return 1;
4        if (n <= 0 || presses < 0) return 0;
5        if (n == 1) return 2;
6        else if (n == 2) return (presses == 1) ? 3 : 4;
7        else return (presses == 1) ? 4 : ((presses == 2) ? 7 : 8);
8    }
9}