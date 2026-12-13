// Last updated: 12/13/2026, 9:13:06 AM
class Solution {
    public String removeOccurrences(String s, String part) {
        while(s.contains(part)) s=s.replaceFirst(part,"");
            return s;
    }
}