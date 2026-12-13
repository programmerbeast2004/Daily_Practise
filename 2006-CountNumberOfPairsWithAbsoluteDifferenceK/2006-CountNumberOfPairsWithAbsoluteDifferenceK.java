// Last updated: 12/13/2026, 9:12:31 AM
class Solution {
    public int countKDifference(int[] nums, int k) {
        int c=0;
        Map<Integer,Integer> map=new HashMap<>();
        for(int i:nums){
            map.put(i,map.getOrDefault(i,0)+1);
            c+=map.getOrDefault(i-k,0)+map.getOrDefault(i+k,0);
        }
        return c;
    }
}