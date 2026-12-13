# Last updated: 12/13/2026, 8:52:20 AM
class Solution:
    def generateValidStrings(self, n: int, k: int) -> list[str]:
        ans=[]

        for mask in range(1<<n):
            s=bin(mask)[2:].zfill(n)

            if "11" in s:
                continue

            cost=0
            for i in range(n):
                if s[i]=='1':
                    cost+=i

            if cost<=k:
                ans.append(s)

        return ans