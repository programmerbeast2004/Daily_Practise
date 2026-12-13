// Last updated: 12/13/2026, 8:52:21 AM
class Solution {
    public boolean validDigit(int n, int x) {
        String num=String.valueOf(n);
        char dt=(char)(x+'0');
        boolean nb=num.charAt(0)!=dt;
        boolean ct=num.indexOf(dt)!=-1;
        return nb &&ct;
    }
}