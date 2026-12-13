// Last updated: 12/13/2026, 9:18:17 AM
class Solution {
    public double angleClock(int hour, int minutes) {
        double res=Math.abs(30*hour-(5.5*minutes));
        return Math.min(res,360-res);
    }
}