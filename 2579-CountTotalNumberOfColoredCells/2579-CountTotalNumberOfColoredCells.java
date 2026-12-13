// Last updated: 12/13/2026, 9:06:56 AM
class Solution {
    public long coloredCells(int n) {
        long cell=0;
        for(int i=1;i<=n;i++){
            if(i==1){
                cell=1;
            }
            else{
                cell+=4*(i-1);
            }
        }
        return cell;
    }
}