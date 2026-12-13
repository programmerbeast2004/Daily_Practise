// Last updated: 12/13/2026, 9:08:37 AM
class Solution {
    public int arithmeticTriplets(int[] nums, int diff) {
        int n=nums.length;
        int c=0;
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                for(int k=j+1;k<n;k++){
                    if((nums[j]-nums[i]==diff)&&(nums[k]-nums[j]==diff)){
                        c++;
                    }
                }
            }
        }
        return c;
    }
}