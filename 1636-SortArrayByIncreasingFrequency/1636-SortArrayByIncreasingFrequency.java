// Last updated: 12/13/2026, 9:15:30 AM
class Solution {
    public int[] frequencySort(int[] nums) {
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int num:nums){
            map.put(num,map.getOrDefault(num,0)+1);
        }

        Integer[] n=new Integer[nums.length];
        for(int i=0;i<nums.length;i++){
            n[i]=nums[i];
        }

        Arrays.sort(n,(a,b)->{
            int fa=map.get(a);
            int fb=map.get(b);
            if(fa!=fb){
                return fa-fb;
            }
            return b-a;
        });

        for(int i=0;i<nums.length;i++){
            nums[i]=n[i];
        }
        return nums;
    }
}