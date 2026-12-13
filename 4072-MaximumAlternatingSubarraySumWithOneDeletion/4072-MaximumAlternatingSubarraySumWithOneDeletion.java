// Last updated: 12/13/2026, 8:51:12 AM
class Solution {
    public long maxAlternatingSum(int[] nums) {
        long add=Long.MIN_VALUE/2;
        long sub=Long.MIN_VALUE/2;
        long delAdd=Long.MIN_VALUE/2;
        long delSub=Long.MIN_VALUE/2;

        long ans=Long.MIN_VALUE;

        for(int x:nums){
            long na=Math.max(x,sub+x);
            long ns=add-x;

            long nda=Math.max(delSub+x,add);
            long nds=Math.max(delAdd-x,sub);

            add=na;
            sub=ns;
            delAdd=nda;
            delSub=nds;

            ans=Math.max(ans,Math.max(add,Math.max(sub,Math.max(delAdd,delSub))));
        }
        return ans;
    }
}