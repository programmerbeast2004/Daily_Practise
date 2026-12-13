// Last updated: 12/13/2026, 9:11:58 AM
class Solution {
    public int countVowelSubstrings(String word) {
        int c=0;
        for(int i=0;i<word.length();i++){
            Set<Character>set=new HashSet<>();
            for(int j=i;j<word.length();j++){
                char ch=word.charAt(j);

                if("aeiou".indexOf(ch)==-1){
                    break;
                }
                set.add(ch);

                if(set.size()==5){
                    c++;
                }
            }
        }
        return c;
    }
}