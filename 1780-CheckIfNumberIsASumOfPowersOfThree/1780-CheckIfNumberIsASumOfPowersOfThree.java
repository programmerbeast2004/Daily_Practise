// Last updated: 12/13/2026, 9:14:29 AM
class Solution {
    public boolean checkPowersOfThree(int n) {
        while(n>0){
            int rem=n%3;
            if(rem==2){
                return false;
            }
            n=n/3;
        }
        return true;
    }
}