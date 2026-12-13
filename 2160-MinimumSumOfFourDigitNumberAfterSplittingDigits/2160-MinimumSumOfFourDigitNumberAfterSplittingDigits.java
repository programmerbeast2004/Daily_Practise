// Last updated: 12/13/2026, 9:10:53 AM
class Solution {
    public int minimumSum(int num) {
        int[]ans=new int[4];
        for(int i=0;i<4;i++){
            ans[i]=num%10;
            num/=10;
        }
        Arrays.sort(ans);
        int a1=ans[0]*10+ans[2];
        int a2=ans[1]*10+ans[3];
        return a1+a2;
    }
}