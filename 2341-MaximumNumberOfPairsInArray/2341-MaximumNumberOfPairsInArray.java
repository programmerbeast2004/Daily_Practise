// Last updated: 12/13/2026, 9:08:53 AM
class Solution {
    public int[] numberOfPairs(int[] nums) {
        Arrays.sort(nums);
        int pairs=0;

        for(int i=1;i<nums.length;i++){
            if(nums[i]==nums[i-1]){
                pairs++;
                i++;
            }
        }

        return new int[]{pairs,nums.length-2*pairs};
    }
}