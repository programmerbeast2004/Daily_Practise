// Last updated: 12/13/2026, 9:04:09 AM
class Solution {
    public long minimumSteps(String s) {
        long count0=0;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='0')count0+=1;
        }
        long ans=0;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='1'){
                ans+=count0;
            }else{
                count0--;
            }
        }
        return ans;
    }
}