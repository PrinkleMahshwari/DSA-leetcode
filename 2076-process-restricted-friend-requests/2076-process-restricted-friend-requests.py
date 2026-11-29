from typing import List

class Solution:
    def friendRequests(self, n: int, restrictions: List[List[int]], requests: List[List[int]]) -> List[bool]:
        parent = list(range(n))

        def find(x: int) -> int:
            if parent[x] != x:
                parent[x] = find(parent[x])
            return parent[x]

        def union(x: int, y: int) -> None:
            root_x = find(x)
            root_y = find(y)
            if root_x != root_y:
                parent[root_y] = root_x

        result = [False] * len(requests)

        for i, (u, v) in enumerate(requests):
            root_u = find(u)
            root_v = find(v)

            if root_u == root_v:
                result[i] = True
                continue

            valid = True
            for x, y in restrictions:
                root_x = find(x)
                root_y = find(y)

                if (root_x == root_u and root_y == root_v) or (root_x == root_v and root_y == root_u):
                    valid = False
                    break

            if valid:
                union(root_u, root_v)
                result[i] = True

        return result
