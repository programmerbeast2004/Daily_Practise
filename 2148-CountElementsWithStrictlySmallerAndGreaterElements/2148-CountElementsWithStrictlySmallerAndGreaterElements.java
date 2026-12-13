// Last updated: 12/13/2026, 9:10:48 AM
class Solution {
    public int countElements(int[] nums) {
        int min=Integer.MAX_VALUE;
        int max=Integer.MIN_VALUE;
        for(int num:nums){
            min=Math.min(num,min);
            max=Math.max(num,max);
        }
        int c=0;
        for(int num:nums){
            if(num>min && num<max){
                c++;
            }
        }
        return c++;
    }
}