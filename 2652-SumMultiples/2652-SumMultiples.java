// Last updated: 12/13/2026, 9:05:55 AM
class Solution {
    public int sumOfMultiples(int n) {
        int s=0;
        for(int i=1;i<=n;i++){
            if((i%3==0)||(i%5==0)||(i%7==0)) s=s+i;
        }
        return s;
    }
}