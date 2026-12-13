// Last updated: 12/13/2026, 9:07:22 AM
class Solution {
    public int countDigits(int num) {
        int temp=num;
        int c=0;
        for(int i=temp;i>0;i=i/10){
            int dt=i%10;
            if(temp%dt==0){
                c++;
            }

        }
        return c;
    }
}