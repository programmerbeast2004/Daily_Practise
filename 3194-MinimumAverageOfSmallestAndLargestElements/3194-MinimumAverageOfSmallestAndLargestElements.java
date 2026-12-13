// Last updated: 12/13/2026, 9:02:13 AM
class Solution {
    public double minimumAverage(int[] nums) {
        Arrays.sort(nums);
        int i=0;
        int j=nums.length-1;
        double ans=Double.MAX_VALUE;
        while(i<j){
            double avg=(nums[i]+nums[j])/2.0;
            ans=Math.min(ans,avg);
            i++;
            j--;
        }
        return ans;
    }
}