# Last updated: 12/13/2026, 8:50:59 AM
from collections import Counter
class Solution(object):
    def rearrangeArray(self, nums):
        """
        :type nums: List[int]
        :rtype: List[int]
        """
        c=Counter(nums)
        ans=[]

        while c:
            for x in sorted(c):
                ans.append(x)
                c[x]-=1
                if c[x]==0:
                    del c[x]

        return ans
        