class Solution:
    def isPalindrome(self, s: str) -> bool:
        s_clean = ""
        lst = []
        lst1 = []
        s = s.lower()
        s = s.replace(" ", "")
        for c in s:
            if c.isalnum():
                s_clean += c
        for i in s_clean:
            lst.append(i)
        for i in s_clean:
            a = lst.pop()
            lst1.append(a)
        b = "".join(lst1)
        result = b == s_clean
        return result