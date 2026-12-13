# Last updated: 12/13/2026, 8:57:25 AM
from collections import deque
class Solution(object):
    def maximumSum(self, nums, m, l, r):
        """
        :type nums: List[int]
        :type m: int
        :type l: int
        :type r: int
        :rtype: int
        """
        n=len(nums)
        pre=[0]*(n+1)

        for i in range(n):
            pre[i+1]=pre[i]+nums[i]

        NEG=-10**18

        dp=[[NEG]*(m+1) for _ in range(n+1)]

        for i in range(n+1):
            dp[i][0]=0
        for k in range(1,m+1):
            dq=deque()
            for i in range(n+1):
                j=i-l
                if j>=0:
                    val=dp[j][k-1]-pre[j]

                    while dq and dq[-1][1]<=val:
                        dq.pop()
                    dq.append((j,val))

                while dq and dq[0][0]<i-r:
                    dq.popleft()

                dp[i][k]=dp[i-1][k]

                if dq:
                    dp[i][k]=max(dp[i][k],pre[i]+dq[0][1])
                
        return max(dp[n][1:])
        