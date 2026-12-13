// Last updated: 12/13/2026, 9:04:54 AM
class Solution {
    public int countPairs(List<Integer> nums, int target) {
        Collections.sort(nums);
        int l=0,r=nums.size()-1;
        int ans=0;
        while(l<r){
            if(nums.get(l)+nums.get(r)<target){
                ans+=(r-l);
                l++;
            }
            else{
                r--;
            }
        }
        return ans;
    }
}