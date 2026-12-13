// Last updated: 12/13/2026, 8:57:21 AM
class Solution {
    public int minimumFlips(int n) {
        String s=Integer.toBinaryString(n);
        String r=new StringBuilder(s).reverse().toString();
        int f=0;
        for(int i=0;i<s.length();i++){
        if(s.charAt(i)!=r.charAt(i)){
            f++;
        }
        }
        return f;
    }
}