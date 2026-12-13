// Last updated: 12/13/2026, 9:15:37 AM
class Solution {
    public int minOperations(String[] logs) {
        int d=0;
        for(String log:logs){
            if(log.equals("../")){
                if(d>0)d--;
            }
            else if(!log.equals("./")){
                d++;
            }
        }
        return d;
    }
}