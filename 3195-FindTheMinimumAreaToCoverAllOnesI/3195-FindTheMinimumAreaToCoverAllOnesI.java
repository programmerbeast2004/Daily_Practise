// Last updated: 12/13/2026, 9:02:18 AM
class Solution {
    public int minimumArea(int[][] grid) {
        int maxR=-1;
        int minR=grid.length;
        int maxC=-1;
        int minC=grid[0].length;
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                if(grid[i][j]==1){
                    if(i>=maxR) maxR=i;
                    if(i<=minR) minR=i;
                    if(j>=maxC) maxC=j;
                    if(j<=minC) minC=j;
                }
            }
        }
        System.out.println(minR+" "+maxR+" "+minC+" "+maxC);
        return (maxR-minR+1) *(maxC-minC+1);

    }
}