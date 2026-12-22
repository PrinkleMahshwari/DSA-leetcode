class Solution:
    def minDeletion(self, s: str, k: int) -> int:
        freq = [0] * 26
        for ch in s: freq[ord(ch) - 97] += 1

        counts = [count for count in freq if count > 0]
        distinct = len(counts)
        if distinct <= k: return 0

        counts.sort()

        return sum(counts[:distinct - k])
