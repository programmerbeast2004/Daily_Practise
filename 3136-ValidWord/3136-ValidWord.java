// Last updated: 12/13/2026, 9:02:44 AM
class Solution {
    public boolean isValid(String word) {
		return word.matches("(?i)(?=^.*[b-df-hj-np-tv-z])(?=.*[aieou])^[a-z0-9]{3,}$");
    }
}