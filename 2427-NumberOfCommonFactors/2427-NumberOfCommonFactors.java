// Last updated: 12/13/2026, 9:08:04 AM
class Solution {
    public int commonFactors(int a, int b) {
        int c=0;
        int lt=Math.min(a,b);
        for(int i=1;i<=lt;i++){
            if(a%i==0&&b%i==0){
                c++;
            }
        }
        return c;
    }
}