// Last updated: 12/13/2026, 9:07:10 AM
class Solution {
    public int differenceOfSum(int[] nums) {
        int es=0, ds=0;
        for(int num:nums){
            es+=num;
            int temp=num;
            while(temp>0){
                ds+=temp%10;
                temp/=10;
            }
        }
        return Math.abs(ds-es);
    }
}