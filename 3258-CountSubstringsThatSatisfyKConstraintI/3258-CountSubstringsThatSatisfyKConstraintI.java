// Last updated: 12/13/2026, 9:01:45 AM
class Solution {
    public int countKConstraintSubstrings(String s, int k) {
        int l=0,o=0,z=0,c=0;
        for(int r=0;r<s.length();r++){
            if(s.charAt(r)=='0'){
                o++;
            }
            else{
                z++;
            }
            while(o> k && z>k){
                if(s.charAt(l)=='0'){
                    o--;
                }
                else{
                    z--;
                }
                l++;
            }
            c+=r-l+1;
        }
        return c;
    }
}