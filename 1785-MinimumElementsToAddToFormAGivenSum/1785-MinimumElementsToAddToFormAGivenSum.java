// Last updated: 12/13/2026, 9:14:16 AM
class Solution {
    public int minElements(int[] nums, int limit, int goal) {
        long sum=0;
        for(int x:nums){
            sum+=x;
        }
        long diff=Math.abs(goal-sum);
        long res=(diff+limit-1)/limit;
        return (int)res;
    }
}