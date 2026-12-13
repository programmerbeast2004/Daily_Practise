// Last updated: 12/13/2026, 8:50:39 AM
class Solution {
    public int countValidStrings(int n, int k) {
        int MOD=1000000007;
        long totalW=1;

        for(int i=0;i<n;i++){
            if(i<k){
                totalW=(totalW*26)%MOD;
            }
            else{
                totalW=(totalW*25)%MOD;
            }
        }
        return (int) totalW;
    }
}