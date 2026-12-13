// Last updated: 12/13/2026, 9:15:24 AM
class Solution {
    public int[] decrypt(int[] code, int k) {
        int n=code.length;
        int[]arr=new int[n];
        if(k>0){
            for (int i = 0; i < n; i++) {
                int sum = 0;
                for (int j = 1; j <= k; j++) {
                    sum += code[(i + j) % n];
                }
                arr[i] = sum;
            }
        }
        else if(k<0){
            int K=Math.abs(k);
            for (int i = 0; i < n; i++) {
                int sum = 0;
                for (int j = 1; j <= K; j++) {
                    sum += code[(i-j+n) % n];
                }
                arr[i] = sum;
            }
        }
        return arr;
    }
}