// Last updated: 12/13/2026, 9:13:43 AM
class Solution {
    public int getXORSum(int[] arr1, int[] arr2) {
        int xor1=Bitwise_XOR(arr1);
        int xor2=Bitwise_XOR(arr2);
        return xor1&xor2;

    }
    public static int Bitwise_XOR(int[] arr){
        int xor=0;
        for(int v:arr){
            xor^=v;
        }
        return xor;
    }
}