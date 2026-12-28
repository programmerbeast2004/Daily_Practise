// Last updated: 12/28/2026, 6:17:48 AM
1class Solution {
2    public int passThePillow(int n, int time) {
3        int completed = time / (n-1);
4        int remaining = time % (n-1);
5        int ans = 0;
6        if (completed % 2 != 0) {
7            ans = n - remaining;
8        } else {
9            ans = remaining + 1;
10        }
11        return ans;
12    }
13}