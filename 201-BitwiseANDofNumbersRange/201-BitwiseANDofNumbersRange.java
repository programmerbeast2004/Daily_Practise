// Last updated: 10/24/2026, 6:59:08 PM
class Solution {
    public int rangeBitwiseAnd(int left, int right) {
        while(right > left){
            right = right & (right - 1);
        }
        return right;
    }
}