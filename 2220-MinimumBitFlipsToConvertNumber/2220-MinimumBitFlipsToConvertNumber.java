// Last updated: 12/13/2026, 9:10:11 AM
class Solution {
    public int minBitFlips(int x, int y) {
        int c=0;
        int xor=x^y;
        while(xor!=0){
            xor=xor&(xor-1);
            c++;
        }
        return c;
    }
}