// Last updated: 12/13/2026, 9:12:42 AM
class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb=new StringBuilder();
        for(String word:words){
            sb.append(word);

            if(sb.toString().equals(s)){
                return true;
            }
        }
        return false;

    }
}