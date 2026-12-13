// Last updated: 12/13/2026, 8:52:00 AM
class Solution {
    public long minArraySum(int[] nums) {
        HashSet<Integer> set=new HashSet<>();
        for(int x:nums)
            set.add(x);

        long sum=0;
        for(int x:nums){
            int best=x;
            for(int d=1;d*d<=x;d++){
                if(x%d==0){
                    if(set.contains(d))
                        best=Math.min(best,d);

                    if(set.contains(x/d))
                        best=Math.min(best,x/d);
                }
            }
            sum+=best;
        }
        return sum;
    }
}