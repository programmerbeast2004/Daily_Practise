// Last updated: 12/13/2026, 9:06:02 AM
class Solution {
    public int[] rowAndMaximumOnes(int[][] mat) {
        int r=0;
        int max=0;
        for(int i=0;i<mat.length;i++){
            int count=0;
            for(int j=0;j<mat[0].length;j++){
                if(mat[i][j]==1){
                    count++;
                }
                if(count>max){
                    max=count;
                    r=i;
                }
            }
        }
        return new int[]{r,max};
    }
}