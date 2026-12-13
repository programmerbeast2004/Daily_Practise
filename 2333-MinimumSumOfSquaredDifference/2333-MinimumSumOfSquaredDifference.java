// Last updated: 12/13/2026, 9:08:57 AM
class Solution {
    public long minSumSquareDiff(int[] nums1, int[] nums2, int k1, int k2) {
        int[] countDiff=new int[100001];
        int n=nums1.length;

        for(int i=0;i<n;i++){
            int d=Math.abs(nums1[i]-nums2[i]);
            countDiff[d]++;
        }

        long k=(long)(k1+k2);

        for(int curr=100000;curr>0 && k>0;curr--){
            int countOps=(int)Math.min(countDiff[curr],k);
            countDiff[curr]-=countOps;
            countDiff[curr-1]+=countOps;
            k-=countOps;
        }

        long res=0;

        for(int d=1;d<=100000;d++){
            res+=(long)countDiff[d]*d*d;
        }

        return res;

    }
}