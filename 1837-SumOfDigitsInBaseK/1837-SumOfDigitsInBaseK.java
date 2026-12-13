// Last updated: 12/13/2026, 9:13:39 AM
class Solution {
    public int sumBase(int n, int k) {
        int s=0;
        for(int i=n;i>0;i=i/k){
            s=s+i%k;
        }
        return s;
    }
}