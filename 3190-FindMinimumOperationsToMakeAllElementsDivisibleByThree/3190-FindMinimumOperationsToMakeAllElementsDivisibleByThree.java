// Last updated: 12/13/2026, 9:02:04 AM
class Solution {
    public int minimumOperations(int[] nums) {
        int c=0;
        for(int num:nums){
            if(num%3!=0){
                c++;
            }
        }
        return c;
    }
}