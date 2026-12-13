// Last updated: 12/13/2026, 8:51:01 AM
class Solution {
    public int minRotations(int n, String s) {
        int ans=0;

        int prev=0;
        for(int i=0;i<n;i++){
            int cur=s.charAt(i)-'0';
            ans+=dist(prev,cur);
            prev=cur;
        }

        int best=ans;
        int last=s.charAt(n-1)-'0';

        for(int i=0;i<n;i++){
            int cur=s.charAt(i)-'0';
            int before=(i==0)?0:s.charAt(i-1)-'0';

            int oe=dist(before,cur);
            int ne=dist(before,last);

            best=Math.min(best,ans-oe+ne);
        }
        return best;
    }
    private int dist(int a,int b){
        int d=Math.abs(b-a);
        return Math.min(d,10-d);
    }
}