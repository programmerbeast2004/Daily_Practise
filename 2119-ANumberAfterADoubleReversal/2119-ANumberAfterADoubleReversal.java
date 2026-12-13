// Last updated: 12/13/2026, 9:11:16 AM
class Solution {
    public boolean isSameAfterReversals(int num) {
        if(num==0) return true;
        return num%10!=0;
    }
}