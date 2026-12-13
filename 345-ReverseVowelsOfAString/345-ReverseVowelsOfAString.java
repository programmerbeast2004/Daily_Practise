// Last updated: 12/13/2026, 9:29:13 AM
class Solution {
    public String reverseVowels(String s) {
        char[] w=s.toCharArray();
        int st=0;
        int e=s.length()-1;
        String v="aeiouAEIOU";
        while(st<e){
            while(st<e && v.indexOf(w[st])==-1){
                st++;
            }
            while(st<e && v.indexOf(w[e])==-1){
                e--;
            }
            char t=w[st];
            w[st]=w[e];
            w[e]=t;

            st++;
            e--;

        }
        return new String(w);
    }
}