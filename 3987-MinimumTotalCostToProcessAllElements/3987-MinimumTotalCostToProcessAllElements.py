# Last updated: 12/13/2026, 8:51:31 AM
class Solution:
    def minimumCost(self, nums: list[int], k: int) -> int:
        MOD=10**9+7

        cur=k
        ops=0
        ans=0

        for x in nums:
            if cur<x:
                need=(x-cur+k-1)//k

                ans=(ans+need*(2*ops+need+1)//2)%MOD
                ops+=need
                cur+=need*k

            cur-=x

        return ans%MOD