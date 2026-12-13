# Last updated: 12/13/2026, 9:18:36 AM
class Solution:
    def canReach(self, arr: List[int], start: int) -> bool:
        n=len(arr)
        vis=set()

        def dfs(i:int)->bool:
            if i<0 or i>=n or i in vis:
                return False
            if arr[i]==0:
                return True
            vis.add(i)
            return dfs(arr[i]+i) or dfs(i-arr[i])
        
        return dfs(start)