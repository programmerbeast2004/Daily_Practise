// Last updated: 12/13/2026, 8:50:37 AM
class Solution {
    public int findMirrorException(int[] nums) {
        Set<Integer> set=new HashSet<>();

        for(int num:nums){
            set.add(num);
        }

        for(int num:set){
            int rev=revs(num);
            if(!set.contains(rev)){
                return num;
            }
        }
        return -1;
    }

    private int revs(int d){
        int rev=0;
        while(d!=0){
            rev=rev*10+(d%10);
            d/=10;
        }
        return rev;
    }
}