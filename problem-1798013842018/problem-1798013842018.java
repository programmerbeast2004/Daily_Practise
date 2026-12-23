// Last updated: 12/23/2026, 1:47:22 PM
1class Solution {
2    public int[] createTargetArray(int[] nums, int[] index) {
3        List<Integer> list=new ArrayList<>();
4
5        for(int i=0;i<nums.length;i++){
6            list.add(index[i], nums[i]);
7        }
8
9        int[] target=new int[nums.length];
10        for(int i=0;i<nums.length;i++){
11            target[i]=list.get(i);
12        }
13
14        return target;
15    }
16}