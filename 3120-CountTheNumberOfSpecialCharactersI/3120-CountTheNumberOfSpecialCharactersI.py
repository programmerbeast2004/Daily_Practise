# Last updated: 12/13/2026, 9:02:35 AM
class Solution(object):
    def numberOfSpecialChars(self, word):
        """
        :type word: str
        :rtype: int
        """
        s=set(word)
        c=0
        for ch in "abcdefghijklmnopqrstuvwxyz":
            if ch in s and ch.upper() in s:
                c+=1
        return c
        