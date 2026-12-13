// Last updated: 12/13/2026, 9:24:23 AM
class Solution {
    public boolean rotateString(String s, String goal) {
        if(s.length()!=goal.length())return false;
        return (s+s).contains(goal);
    }
}