// Last updated: 12/13/2026, 9:02:14 AM
class Solution {
    public int numberOfAlternatingGroups(int[] colors) {
        int g=0;
        int n=colors.length;
        for(int i=1;i<n-1;i++){
            if(colors[i-1]!=colors[i] && colors[i+1]!=colors[i]) g++;
        }
        if(colors[n-1] != colors[n-2] && colors[n-1] != colors[0]) 
            g++;
        if(colors[0] != colors[1] && colors[0] != colors[n-1]) 
            g++;
        return g;
    }
}