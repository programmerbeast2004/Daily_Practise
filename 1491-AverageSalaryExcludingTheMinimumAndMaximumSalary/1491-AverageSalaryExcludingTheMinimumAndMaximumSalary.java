// Last updated: 12/13/2026, 9:16:48 AM
class Solution {
    public double average(int[] salary) {
        Arrays.sort(salary);
        int sum=0;
        for(int i=1;i<salary.length-1;i++){
            sum+=salary[i];
        }
        return (double)sum/(salary.length-2);
    }
}