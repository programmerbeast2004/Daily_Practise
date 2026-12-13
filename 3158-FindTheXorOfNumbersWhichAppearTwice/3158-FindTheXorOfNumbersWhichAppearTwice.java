// Last updated: 12/13/2026, 9:02:27 AM
class Solution {
    public int duplicateNumbersXOR(int[] nums) {
        int[]f=new int[51];
        for(int num:nums){
            f[num]++;
        }
        int res=0;
        for(int i=1;i<=50;i++){
            if(f[i]==2){
                res^=i;
            }
        }
        return res;
    }
}