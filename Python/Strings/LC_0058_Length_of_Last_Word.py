class Solution:
    def lengthOfLastWord(self, s: str) -> int:
        a = s.strip().split()[-1]
        return len(a)