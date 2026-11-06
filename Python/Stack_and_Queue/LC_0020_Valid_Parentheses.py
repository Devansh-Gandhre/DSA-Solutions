class Solution:
    def isValid(self, s: str) -> bool:
        lst = []
        for i in s:
            if i == '(' or i == '[' or i == '{':
                lst.append(i)
            elif lst == []:
                print("Stack empty")
                return False
            else:
                a = lst.pop()
                if a == '(' and i == ')':
                    continue
                elif a == '[' and i == ']':
                    continue
                elif a == '{' and i == '}':
                    continue
                else:
                    return False
        if lst == []:
            return True
        else:
            return False