// Last updated: 12/13/2026, 9:07:05 AM
class Solution {
    public int alternateDigitSum(int n) {
        int dt=0;
        int ans=0;
        while(n!=0){
            ans+=(Math.pow(-1,(dt++)))*n%10;
            n/=10;
        }
        return dt%2==0?-1*ans:ans;
    }
}