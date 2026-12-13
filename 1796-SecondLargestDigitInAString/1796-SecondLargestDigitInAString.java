// Last updated: 12/13/2026, 9:14:21 AM
class Solution {
    public int secondHighest(String st) {
        int l=-1;
        int s=-1;
        for(char ch:st.toCharArray()){
            if(Character.isDigit(ch)){
                int dt=ch-'0';
                if(dt>l){
                    s=l;
                    l=dt;
                }
                else if(dt<l && dt>s){
                    s=dt;
                }
            }
        }
        return s;
    }
}