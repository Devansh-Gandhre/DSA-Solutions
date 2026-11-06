class Solution:
    def isPalindrome(self, x: int) -> bool:
        lst = []
        lst1 = []
        p = str(x)
        for i in p:
            lst.append(i)
        for i in range(len(lst)):
            a = lst.pop()
            lst1.append(a)
        q = "".join(lst1)
        if q == p:
            return True
        else:
            return False