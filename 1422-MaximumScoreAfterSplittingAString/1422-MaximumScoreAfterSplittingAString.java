// Last updated: 12/13/2026, 9:17:08 AM
class Solution {
    public int maxScore(String s) {
        int to=0;
        int no=0;
        int nz=0;
        int b=Integer.MIN_VALUE;

        for(char ch:s.toCharArray()){
            if(ch=='1')to++;
        }
        for(int i=0;i<s.length()-1;i++){
            if(s.charAt(i)=='1')no++;
            else nz++;
            int curr=nz+(to-no);
            b=Math.max(b,curr);
        }
        return b;
    }
}