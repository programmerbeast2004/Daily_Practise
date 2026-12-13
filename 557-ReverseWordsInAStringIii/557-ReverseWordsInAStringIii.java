// Last updated: 12/13/2026, 9:26:57 AM
class Solution {
    public String reverseWords(String s) {
        String[] words=s.split("\\s+");
        StringBuilder sb=new StringBuilder();
        for(String word:words){
            StringBuilder rev=new StringBuilder(word);
            rev.reverse();
            sb.append(rev).append(" ");
        }
        return sb.toString().trim();
    }
}