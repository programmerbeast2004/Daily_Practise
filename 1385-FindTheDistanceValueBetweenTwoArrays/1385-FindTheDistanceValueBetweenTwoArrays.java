// Last updated: 12/13/2026, 9:17:38 AM
class Solution {
    public int findTheDistanceValue(int[] arr1, int[] arr2, int d) {
        int c=0;
        for(int a:arr1){
            boolean valid=true;
            for(int b: arr2){
                if(Math.abs(a-b)<=d){
                    valid=false;
                    break;
                }
            }
            if(valid){
            c++;
            }
            
        }
        return c;
    }
}