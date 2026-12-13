// Last updated: 12/13/2026, 9:16:27 AM

class Solution {
    public int numOfSubarrays(int[] arr) {
        int odd = 0, even = 1;
        int sum = 0, count = 0;
        int mod = 1000000007;

        for(int i = 0; i < arr.length; i++) {
            sum += arr[i];

            if(sum % 2 == 0) {
                count += odd;
                even++;
            }
            else {
                count += even;
                odd++;
            }

            count %= mod;
        }

        return count;
    }
}
