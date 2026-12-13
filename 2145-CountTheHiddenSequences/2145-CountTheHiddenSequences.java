// Last updated: 12/13/2026, 9:11:07 AM
class Solution {
    public int numberOfArrays(int[] differences, int lower, int upper) {
        long sum=0,min=0,max=0;
        for(int x:differences){
            sum+=x;
            min = Math.min(min, sum);
            max = Math.max(max, sum);   
        }
        return (int) Math.max(0, (upper - lower) - (max - min) + 1);
        }
    }
