// Last updated: 12/13/2026, 9:17:04 AM
class Solution {
    public boolean kLengthApart(int[] nums, int k) {
        int c=k+1;
        for(int num:nums){
            if(num==1){
                if(c<k)return false;
                c=0;
            }
            else{
                c++;
            }
        }
        return true;
    }
}