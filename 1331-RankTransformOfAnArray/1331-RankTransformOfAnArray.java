// Last updated: 12/13/2026, 9:20:24 AM
class Solution {
    public int[] arrayRankTransform(int[] arr) {
        int[] temp=arr.clone();

        Arrays.sort(temp);

        HashMap<Integer,Integer> map=new HashMap<>();

        int r=1;

        for(int x:temp){
            if(!map.containsKey(x)){
                map.put(x,r++);
            }
        }

        for(int i=0;i<arr.length;i++){
            arr[i]=map.get(arr[i]);
 
        }

        return arr;
    }
}