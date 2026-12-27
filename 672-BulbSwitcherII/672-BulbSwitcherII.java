// Last updated: 12/28/2026, 5:22:38 AM
1class Solution {
2    public int flipLights(int n, int presses) {
3        n = Math.min(n, 3);
4        
5        if (presses == 0) {
6            return 1;
7        }
8        if (presses == 1) {
9            return new int[]{2, 3, 4}[n - 1];
10        }
11        if (presses == 2) {
12            return new int[]{2, 4, 7}[n - 1];
13        }
14        
15        return new int[]{2, 4, 8}[n - 1];
16    }
17}
18