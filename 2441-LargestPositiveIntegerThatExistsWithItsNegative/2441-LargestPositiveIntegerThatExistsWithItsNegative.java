// Last updated: 12/13/2026, 9:08:00 AM
class Solution {
    public int findMaxK(int[] nums) {
        HashSet<Integer>set=new HashSet<>();
        int ans=-1;
        for(int num:nums){
            set.add(num);
            int k=-1*num;
            if(set.contains(k)){
                ans=Math.max(ans,Math.abs(num));
            }
        }
        return ans;
    }
}