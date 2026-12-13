// Last updated: 12/13/2026, 9:30:51 AM
class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        HashMap<Integer, HashSet<Integer>> map = new HashMap<>();
        for (int i = 0; i < numCourses; i++) {
            map.put(i, new HashSet<>());
        }
        int[] in = new int[map.size()];
        for (int[] pre : prerequisites) {
            int c = pre[0];
            int p = pre[1];
            map.get(p).add(c);
            in[c]++;
        }
        Queue<Integer> pq=new LinkedList<>();
        for(int i=0;i<in.length;i++){
            if(in[i]==0){
                pq.add(i);
            }
        }
        int[] ans=new int[numCourses];
        int idx=0;
        while(!pq.isEmpty()){
            int rp=pq.poll();
            ans[idx++]=rp;
            for(int nbrs:map.get(rp)){
                in[nbrs]--;
                if(in[nbrs]==0){
                    pq.add(nbrs);
                }
            }
        }
        if(idx!=numCourses){
            return new int[0];
        }
        return ans;



    }
}