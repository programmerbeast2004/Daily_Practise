// Last updated: 12/13/2026, 9:01:32 AM
class Solution {
    public char kthCharacter(int k) {
        return (char)('a'+Integer.bitCount(k-1));
    }
}