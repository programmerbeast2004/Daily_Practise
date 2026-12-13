# Last updated: 12/13/2026, 8:52:08 AM
class Solution(object):
    def countWordOccurrences(self, chunks, queries):
        """
        :type chunks: List[str]
        :type queries: List[str]
        :rtype: List[int]
        """
        s="".join(chunks)
        mp={}
        n=len(s)
        i=0

        while i<n:
            if not s[i].islower():
                i+=1
                continue
            st=i
            while i<n and (
                s[i].islower() or (s[i]=='-' and i>st and i<n-1 and s[i-1].islower() and s[i+1].islower())
            ):
                i+=1
            w=s[st:i]
            mp[w]=mp.get(w,0)+1
        ans=[]
        for q in queries:
            ans.append(mp.get(q,0))
        return ans