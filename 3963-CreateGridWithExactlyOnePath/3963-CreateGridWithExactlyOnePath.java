// Last updated: 12/13/2026, 8:51:37 AM
class Solution {
    public String[] createGrid(int m, int n) {
        String[] ans=new String[m];
        StringBuilder curr=new StringBuilder();
        StringBuilder mask=new StringBuilder();

        for(int i=0;i<n-1;i++){
            curr.append('.');
            mask.append('#');
        }
        curr.append('.');
        mask.append('.');

        ans[0]=curr.toString();
        for(int i=1;i<m;i++){
            ans[i]=mask.toString();
        }
        return ans;
    }
}