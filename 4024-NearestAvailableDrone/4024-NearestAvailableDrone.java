// Last updated: 12/13/2026, 8:51:16 AM
class Solution {
    public int nearestDrone(int[][] drones, int[] target) {
        int bi=-1;
        int mi=Integer.MAX_VALUE;

        for(int i=0;i<drones.length;i++){
            int x=drones[i][0];
            int y=drones[i][1];
            int range=drones[i][2];

            int d=Math.abs(x-target[0])+Math.abs(y-target[1]);

            if(d<=range){
                if(d<mi){
                    mi=d;
                    bi=i;
                }
            }
        }
        return bi;
    }
}