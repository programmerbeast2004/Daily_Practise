// Last updated: 12/13/2026, 9:13:13 AM
class Solution {
    public boolean canReach(String s, int minJump, int maxJump) {
        int n=s.length();
        boolean[]dp=new boolean[n];
        dp[0]=true;

        int reach=0;

        for(int i=1;i<n;i++){
            if(i-minJump>=0 && dp[i-minJump]){
                reach++;
            }
            if(i-maxJump-1>=0 && dp[i-maxJump-1]){
                reach--;
            }
            dp[i]=(reach>0 && s.charAt(i)=='0');
        }
        return dp[n-1];
    }
}