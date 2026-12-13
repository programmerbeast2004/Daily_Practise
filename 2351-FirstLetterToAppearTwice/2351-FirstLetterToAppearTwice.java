// Last updated: 12/13/2026, 9:08:52 AM
class Solution {
    public char repeatedCharacter(String s) {
        boolean[]f=new boolean[26];
        for(char c:s.toCharArray()){
            if(f[c-'a']){
                return c;
            }
            f[c-'a']=true;
        }
        return ' ';
    }
}