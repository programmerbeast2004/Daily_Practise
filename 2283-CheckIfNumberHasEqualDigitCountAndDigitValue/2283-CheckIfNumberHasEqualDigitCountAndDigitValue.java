// Last updated: 12/13/2026, 9:09:27 AM
class Solution {
    public boolean digitCount(String num) {
        int[] freq=new int[10];

        for(int i=0;i<num.length();i++){
            int dt=num.charAt(i)-'0';
            freq[dt]++;
        }
        for(int i=0;i<num.length();i++){
            int edt=num.charAt(i)-'0';
            if(freq[i]!=edt){
                return false;
            }
        }

        return true;

    }
}