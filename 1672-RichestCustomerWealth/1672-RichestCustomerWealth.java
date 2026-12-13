// Last updated: 12/13/2026, 9:15:13 AM
class Solution {
    public int maximumWealth(int[][] accounts) {
        int max=Integer.MIN_VALUE;
        int m=accounts.length;
        int n=accounts[0].length;
        for(int i=0;i<m;i++){
            int sum=0;
            for(int j=0;j<n;j++){
                sum+=accounts[i][j];
            }
            if(max<=sum){
                max=sum;
            }

        }
        return max;
    }
}