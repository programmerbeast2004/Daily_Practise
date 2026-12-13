// Last updated: 12/13/2026, 9:34:47 AM
class Solution {
    public List<List<Integer>> permuteUnique(int[] nums) {
        List<List<Integer>> res=new ArrayList<>();
        Arrays.sort(nums);
        boolean[]used=new boolean[nums.length];
        backtrack(nums,used,new ArrayList<>(),res);
        return res;
    }
    private static void backtrack(int[]nums,boolean[]used,List<Integer> curr,List<List<Integer>>res){
        if(curr.size()==nums.length){
            res.add(new ArrayList<>(curr));
        }
        for(int i=0;i<nums.length;i++){
            if(used[i])continue;
            if(i>0 && nums[i]==nums[i-1]&& used[i-1]==false) continue;
            used[i]=true;
            curr.add(nums[i]);
            backtrack(nums,used,curr,res);
            curr.remove(curr.size()-1);
            used[i]=false;

        }
    }
}