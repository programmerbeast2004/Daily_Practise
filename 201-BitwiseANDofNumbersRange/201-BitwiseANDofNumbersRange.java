// Last updated: 10/24/2026, 6:56:59 PM
1class Solution {
2    public int rangeBitwiseAnd(int left, int right) {
3        int shift=0;
4        while(left!=right){
5            left=left>>1;
6            right=right>>1;
7            shift++;
8        }
9        return left<<shift;
10    }
11}