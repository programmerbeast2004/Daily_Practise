// Last updated: 12/13/2026, 9:18:21 AM
class Solution {
    public int minFlips(int a, int b, int c) {
        int count=0;
        while(a!=0 || b!=0 || c!=0){
            int ab=a&1;
            int bb=b&1;
            int cb=c&1;
            if(cb==0){
                if(ab==1)count++;
                if(bb==1)count++;
            }
            else{
                if(ab==0 && bb==0)count++;
            }
            a>>=1;
            b>>=1;
            c>>=1;
        }
        return count;
    }
}