// Last updated: 12/13/2026, 9:01:56 AM
class Solution {
    public boolean canAliceWin(int[] nums) {
        int s=0;
        int d=0;
        for(int num:nums){
            if(num<10){
                s+=num;
            }
            else{
                d+=num;
            }
        }
        if(s==d){
            return false;
        }
        return true;
    }
}