# Last updated: 12/13/2026, 9:19:16 AM
class Solution:
    def greatestLetter(self, s: str) -> str:
        ans=""
        for ch in set(s):
            if ch.islower() and ch.upper() in s:
                ans=max(ans,ch.upper())
        return ans
        