# Last updated: 12/13/2026, 8:58:59 AM
class Solution:
    def removeSubstring(self, s: str, k: int) -> str:
        pat = "(" * k + ")" * k
        while(pat in s):
            s=s.replace(pat,"")
        return s

        