// Last updated: 12/13/2026, 9:13:48 AM
class Solution {
    public String replaceDigits(String s) {
        char[]arr=s.toCharArray();
        for(int i=1;i<arr.length;i+=2){
            arr[i]=(char)(arr[i-1]+(arr[i]-'0'));
        }
        return new String(arr);
    }
}