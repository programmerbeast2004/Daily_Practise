// Last updated: 12/13/2026, 9:01:48 AM
class Solution {
    public long findMaximumScore(List<Integer> nums) {
        long res=0, m=0;
        for(int n:nums){
            res+=m;
            m=Math.max(m,n);
        }
        return res;

    }
}