// Last updated: 12/13/2026, 8:58:06 AM
class Solution {
    public int maxDistinct(String s) {
        boolean[] used=new boolean[256];
        int count=0;
        for(char c:s.toCharArray()){
            if(!used[c]){
                count++;
                used[c]=true;
            }
        }
        return count;
    }
}