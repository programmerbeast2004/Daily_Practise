// Last updated: 12/13/2026, 8:50:56 AM
class Solution {
    public boolean threeFibonacciSum(int n) {
        int a=0,b=1,c=1;

        while(a+b+c<n){
            
            a=b;
            b=c;
            c=a+b;
        }

        return (a+b+c==n);
    }
}