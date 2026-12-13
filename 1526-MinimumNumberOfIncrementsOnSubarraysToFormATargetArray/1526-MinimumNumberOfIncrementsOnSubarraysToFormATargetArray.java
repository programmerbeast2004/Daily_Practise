// Last updated: 12/13/2026, 9:16:23 AM
class Solution {
    public int minNumberOperations(int[] target) {
        int n=target.length;
        int sum=target[0];
        for(int i=1;i<n;i++){
            if(target[i]>target[i-1]){
                sum+=target[i]-target[i-1];
            }
        }
        return sum;
    }
}