// Last updated: 12/13/2026, 9:05:25 AM
class Solution {
    public int minimizedStringLength(String s) {
        HashSet<Character> set=new HashSet<>();
        for(char c:s.toCharArray()){
            set.add(c);
        }
        return set.size();
    }
}