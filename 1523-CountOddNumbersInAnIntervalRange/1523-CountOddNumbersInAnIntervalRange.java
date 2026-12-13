// Last updated: 12/13/2026, 9:16:31 AM
class Solution {
    public int countOdds(int low, int high) {
        if(low%2==0)low++;
        int c=0;
        for(int i=low;i<=high;i+=2){
            if(i%2!=0){
                c++;
            }
        }
        return c;
    }
}