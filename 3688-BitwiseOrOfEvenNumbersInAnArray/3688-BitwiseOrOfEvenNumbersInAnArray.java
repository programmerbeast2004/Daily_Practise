// Last updated: 12/13/2026, 8:59:10 AM
class Solution {
    public int evenNumberBitwiseORs(int[] nums) {
        int or=0;
        for(int num:nums){
            if(num%2==0){
                or=or | num;
            }

        }
        return or;
    }
}