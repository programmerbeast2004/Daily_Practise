# Last updated: 12/13/2026, 8:51:46 AM
class Solution:
    def checkGoodInteger(self, n: int) -> bool:
        sum=0
        dsum=0
        while(n>0):
            d=n%10
            sum+=d
            dsum+=d*d
            n//=10
        return (dsum-sum>=50)