// Last updated: 12/13/2026, 8:51:17 AM
class Solution {
    public int minPenalty(int period, int[] lights, int[] arrivalTime) {
        int maxl=0;
        for(int l:lights){
           maxl=Math.max(maxl,l); 
        }
        int ans=0;
        for(int a:arrivalTime){
            int r=a%period;
            int wait;
            if(r<maxl){
                wait=0;
            }
            else{
                wait=period-r;
            }
            ans=Math.max(ans,wait);
        }
        return ans;
    }
}