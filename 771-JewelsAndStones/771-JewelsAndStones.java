// Last updated: 12/13/2026, 9:24:41 AM
class Solution {
    public int numJewelsInStones(String jewels, String stones) {
        int c=0;
        int n=stones.length();
        int m=jewels.length();
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(jewels.charAt(j)==stones.charAt(i)){
                    c++;
                    break;
                }
            }
        }
        return c;
    }
}