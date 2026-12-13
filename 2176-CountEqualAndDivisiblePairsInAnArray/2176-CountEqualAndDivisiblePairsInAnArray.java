// Last updated: 12/13/2026, 9:10:40 AM
class Solution {
    public int countPairs(int[] nums, int k) {
        int ans=0;
        int n=nums.length;
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                if(nums[i]==nums[j]&& (i*j)%k==0) ans++;
            }
        }
        return ans;
    }
}