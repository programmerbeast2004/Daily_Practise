// Last updated: 12/13/2026, 8:51:52 AM
class Solution {
    public int countKthRoots(int l, int r, int k) {
        // int le=(int)Math.ceil(Math.pow(l,1.0/k));
        // int re=(int)Math.floor(Math.pow(r,1.0/k));
        int le=(int)Math.ceil(Math.pow(l,1.0/k));
        int re=(int)Math.pow(r,1.0/k);

        while(Math.pow(re+1,k)<=r){
            re++;
        }
        while(Math.pow(re,k)>r){
            re--;
        }
        return Math.max(0,re-le+1);
    }
}