// Last updated: 12/31/2026, 7:35:57 PM
1public class Solution extends VersionControl {
2    public int firstBadVersion(int n) {
3        int start = 1, end = n, ans = -1;
4        while (start <= end) {
5            int mid = start + (end - start)/2;
6            if (!isBadVersion(mid)) {
7                start = mid + 1;
8            }
9            else {
10                ans = mid;
11                end = mid - 1;
12            }
13        }
14        return ans;
15    }
16}