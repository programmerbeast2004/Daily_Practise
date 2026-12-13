// Last updated: 12/13/2026, 9:05:43 AM
class Solution {
    public boolean doesValidArrayExist(int[] derived) {
        int xor=0;
        for(int v: derived){
            xor^=v;
        }
        return xor==0;
    }
}