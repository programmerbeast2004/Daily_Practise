// Last updated: 12/13/2026, 9:09:35 AM
class Solution {
    public int maximumBags(int[] capacity, int[] rocks, int additionalRocks) {
       
        int n=capacity.length;
        int[] need=new int[n];
        for(int i=0;i<n;i++){
            need[i]=capacity[i]-rocks[i];
        }
        Arrays.sort(need);
        int ct=0;
        for(int i=0;i<n;i++){
            if(need[i]==0){
                ct++;
            }
            else if(additionalRocks>=need[i]){
                additionalRocks-=need[i];
                ct++;
            }
            else{
                break;
            }
        }
        return ct;
    }
}