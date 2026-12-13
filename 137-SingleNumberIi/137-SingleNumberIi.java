// Last updated: 12/13/2026, 9:32:29 AM
class Solution {
    public int singleNumber(int[] nums) {
        int o=0,z=0;
        for(int num:nums){
            o=(o^num)&~z;
            z=(z^num)&~o;
        }
        return o;
    }
}