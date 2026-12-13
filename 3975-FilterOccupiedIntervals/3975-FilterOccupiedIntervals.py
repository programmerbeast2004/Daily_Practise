# Last updated: 12/13/2026, 9:00:32 AM
class Solution(object):
    def filterOccupiedIntervals(self, occupiedIntervals, freeStart, freeEnd):
        """
        :type occupiedIntervals: List[List[int]]
        :type freeStart: int
        :type freeEnd: int
        :rtype: List[List[int]]
        """
        occupiedIntervals.sort()

        merged=[]
        for s,e in occupiedIntervals:
            if merged and s<=merged[-1][-1]+1:
                merged[-1][1]=max(merged[-1][1],e)
            else:
                merged.append([s,e])

        ans=[]
        for s,e in merged:
            if s<freeStart:
                ans.append([s,min(e,freeStart-1)])
            if e>freeEnd:
                ans.append([max(s,freeEnd+1),e])
        return ans        