# Last updated: 12/13/2026, 9:11:41 AM
from collections import defaultdict

class Solution:
    def validArrangement(self, pairs: list[list[int]]) -> list[list[int]]:
        graph = defaultdict(list)
        degree = defaultdict(int)
        res = []

        # Build the graph and calculate outdegree - indegree
        for u, v in pairs:
            graph[u].append(v)
            degree[u] += 1  # Outgoing edge
            degree[v] -= 1  # Incoming edge

        # Default starting node
        start = pairs[0][0]

        # Find the starting node of the Eulerian path
        for node, value in degree.items():
            if value == 1:
                start = node
                break

        # Postorder DFS (Hierholzer's Algorithm)
        def dfs(node):
            while graph[node]:
                nxt = graph[node].pop()

                dfs(nxt)

                # Add edge after exploring the next node
                res.append([node, nxt])

        dfs(start)

        # Reverse because edges were added in postorder
        return res[::-1]