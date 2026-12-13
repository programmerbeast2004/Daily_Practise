// Last updated: 12/13/2026, 8:53:22 AM
class Solution {
public:
    int firstMatchingIndex(string s) {
        int n=s.length();
        for(int i=0;i<n;i++){
            if(s[i]==s[n-i-1]){
                return i;
            }
        }
        return -1;
    }
};