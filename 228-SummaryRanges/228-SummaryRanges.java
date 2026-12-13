// Last updated: 12/13/2026, 9:30:30 AM
class Solution {
    public List<String> summaryRanges(int[] nums) {
        List<String> ans=new ArrayList<>();
        int i=0;
        while(i<nums.length){
            int st=nums[i];
            while(i+1<nums.length && nums[i+1]==nums[i]+1){
                i++;
            }
            int ed=nums[i];
            if(st==ed){
                ans.add(""+st);
            }
            else{
                ans.add(st+"->"+ed);
            }
            i++;
        }
        return ans;
    }
}