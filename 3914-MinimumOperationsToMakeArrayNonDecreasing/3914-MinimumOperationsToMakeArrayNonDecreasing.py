# Last updated: 12/13/2026, 8:53:05 AM
class Solution(object):
    def minOperations(self, nums):
        """
        :type nums: List[int]
        :rtype: int
        """
        cost=0
        for i in range(len(nums)-1):
            if nums[i]>nums[i+1]:
                cost+=nums[i]-nums[i+1]
        return cost
        