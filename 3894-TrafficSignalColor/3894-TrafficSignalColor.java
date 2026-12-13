// Last updated: 12/13/2026, 8:52:52 AM
class Solution {
    public String trafficSignal(int timer) {
        if(timer==0)return "Green";
        else if(timer==30)return "Orange";
        else if(30<timer && timer<=90)return "Red";
        else return "Invalid";
    }
}