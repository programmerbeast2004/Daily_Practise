// Last updated: 12/13/2026, 9:20:47 AM
class Solution {
    public double trimMean(int[] arr) {
        int n=arr.length;
        int off=5*n/100;
        int st=off;
        int ed=n-off;
        double t=ed-st;
        double sum=0;
        Arrays.sort(arr);
        for(int i=st;i<ed;i++){
            sum+=arr[i];
        }
        return sum/t;
    }
}