class Solution:
    def mirrorDistance(self, n: int) -> int:
        def reverse(n):
            lst = []
            for i in str(n):
                lst.append(i)
            lst1 = []
            for i in str(n):
                a = lst.pop()
                lst1.append(a)
            b = "".join(lst1)
            a = int(b) 
            return a
        return abs(n - reverse(n))   