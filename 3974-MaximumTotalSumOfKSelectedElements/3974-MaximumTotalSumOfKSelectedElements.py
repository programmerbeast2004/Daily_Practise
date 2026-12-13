# Last updated: 12/13/2026, 8:51:32 AM
class Solution(object):
    def maxSum(self, nums, k, mul):
        """
        :type nums: List[int]
        :type k: int
        :type mul: int
        :rtype: int
        """
        nums.sort(reverse=True)

        ans=0
        for i in range(k):
            m=mul-i
            x=nums[i]
            ans+=max(x,x*m)

        return ans
        