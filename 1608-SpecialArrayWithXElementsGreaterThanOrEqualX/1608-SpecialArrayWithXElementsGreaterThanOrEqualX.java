// Last updated: 12/13/2026, 9:15:32 AM
class Solution {
    public int specialArray(int[] nums) {
        Arrays.sort(nums);
        
        int st=0;
        int ed=nums.length;

        while(st<=ed){
            int mid=st+(ed-st)/2;
            int ans=count(nums,mid);
            if(ans==mid)return mid;
            else if(ans>mid)st=mid+1;
            else ed=mid-1;
        }
        return -1;
    }
    public int count(int[]nums,int target){
        int ans=0;
        for(int num:nums){
            if(num>=target)ans++;
        }
        return ans;
    }
}