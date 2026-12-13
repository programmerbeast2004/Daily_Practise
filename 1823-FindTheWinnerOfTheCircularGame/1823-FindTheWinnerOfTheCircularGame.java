// Last updated: 12/13/2026, 9:13:51 AM
class Solution {
    public int findTheWinner(int n, int k) {
        return solve(n,k)+1;
    }
    public int solve(int n,int k){
        if(n==1) return 0;
        return (solve(n-1,k)+k)%n;
    }
}