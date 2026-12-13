// Last updated: 12/13/2026, 9:04:29 AM
class Solution {
    public int sumCounts(List<Integer> nums) {
        int sum=0;
        int len=nums.size();

        for(int i=0;i<len;i++){
            boolean[] seen=new boolean[101];
            int dis=0;

            for(int j=i;j<len;j++){
                int num=nums.get(j);
                if(!seen[num]){
                    seen[num]=true;
                    dis++;
                }
                sum+=dis*dis;
            }
        }
        return sum;
    }
}