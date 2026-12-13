// Last updated: 12/13/2026, 8:50:40 AM
class Solution {
    public int minOperations(int[] nums) {
        int n=nums.length;
        Map<Integer,Integer> parent=new HashMap<>();

        int opr=0;

        for(int i=0;i<n/2;i++){
            int a=nums[i];
            int b=nums[n-1-i];

            if(a!=b){
                if(union(parent,a,b)){
                    opr++;
                }
            }
        }
        return opr;
    }

    private int find(Map<Integer,Integer> parent,int x){
        parent.putIfAbsent(x,x);
        if(parent.get(x)!=x){
            parent.put(x,find(parent,parent.get(x)));
        }
        return parent.get(x);
    }

    private boolean union(Map<Integer,Integer> parent,int x,int y){
        int rootx=find(parent,x);
        int rooty=find(parent,y);
        if(rootx==rooty){
            return false;
        }

        parent.put(rootx,rooty);
        return true;
    }
}