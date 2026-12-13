// Last updated: 12/13/2026, 9:03:22 AM
class Solution {
    public String triangleType(int[] nums) {
        int a=nums[0];
        int b=nums[1];
        int c=nums[2];
        if((a+b<=c)||(b+c<=a)||(a+c<=b)) return "none";
        else if((a==b)&&(b==c)) return "equilateral";
        else if((a==b)||(b==c)||(a==c)) return "isosceles";
        else return "scalene";
    }
}