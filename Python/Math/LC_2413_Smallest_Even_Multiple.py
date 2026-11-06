class Solution:
    def smallestEvenMultiple(self, n: int) -> int:
        import math
        a = math.lcm(2, n)
        return a