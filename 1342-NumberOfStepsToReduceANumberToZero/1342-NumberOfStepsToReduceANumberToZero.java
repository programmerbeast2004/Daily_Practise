// Last updated: 12/13/2026, 9:18:19 AM
class Solution {
    public int numberOfSteps(int num) {
        int c=0;
        while(num!=0){
            if(num%2==0){
                num=num/2;
                c++;
            }
            else{
                num=num-1;
                c++;
            }
        }
        return c;
    }
}