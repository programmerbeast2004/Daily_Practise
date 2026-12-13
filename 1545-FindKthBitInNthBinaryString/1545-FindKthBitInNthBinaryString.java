// Last updated: 12/13/2026, 9:16:09 AM
class Solution {
    public char findKthBit(int n, int k) {
        if(n==1){
            return '0';
        }

        int len=(1<<n)-1;
        int mid=(len/2)+1;

        if(k==mid){
            return '1';
        }
        else if(k<mid){
            return findKthBit(n-1,k);
        }
        else{
            int mk=len-k+1;
            char bit=findKthBit(n-1,mk);
            return bit=='0'?'1':'0';
        }

    }
}