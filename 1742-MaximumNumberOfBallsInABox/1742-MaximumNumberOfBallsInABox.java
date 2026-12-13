// Last updated: 12/13/2026, 9:14:49 AM
class Solution {
    public int countBalls(int lowLimit, int highLimit) {
        int[] boxes=new int[46];
        int maxballs=0;

        for(int i=lowLimit;i<=highLimit;i++){
            int sum=sumd(i);
            boxes[sum]++;
            if(boxes[sum]>maxballs){
                maxballs=boxes[sum];
            }
        }
        return maxballs;
    }

    private int sumd(int num){
        int n=num;
        int sum=0;
        while(n>0){
            sum+=n%10;
            n/=10;
        }
        return sum;
    }
}