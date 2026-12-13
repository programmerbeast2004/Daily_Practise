// Last updated: 12/13/2026, 9:03:33 AM
class Solution {
    public int minimumPushes(String word) {
        int p=0;
        int n=word.length();
        for(int i=0;i<n;i++){
            p+=(i/8)+1;
        }
        return p;
    }
}