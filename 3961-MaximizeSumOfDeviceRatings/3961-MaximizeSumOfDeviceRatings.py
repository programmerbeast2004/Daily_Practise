# Last updated: 12/13/2026, 8:59:12 AM
class Solution(object):
    def maxRatings(self, units):
        """
        :type units: List[List[int]]
        :rtype: int
        """
        if len(units[0])==1:
           return sum(r[0] for r in units)
        mn=[]
        sec=[]
        for r in units:
            r.sort()
            mn.append(r[0])
            sec.append(r[1])
        return sum(sec)-min(sec)+min(mn)
        