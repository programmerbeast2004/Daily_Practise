# Last updated: 12/13/2026, 8:51:29 AM
class Solution(object):
    def maxDigitRange(self, nums):
        """
        :type nums: List[int]
        :rtype: int
        """
        mx=-1
        ans=0

        for x in nums:
            t=x
            if t==0:
                d=0
            else:
                mn,mxd=9,0
                while t:
                    r=t%10
                    mn=min(mn,r)
                    mxd=max(mxd,r)
                    t//=10
                d=mxd-mn

            if d>mx:
                mx=d
                ans=x
            elif d==mx:
                ans+=x

        return ans