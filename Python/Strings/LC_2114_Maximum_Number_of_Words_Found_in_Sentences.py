class Solution:
    def mostWordsFound(self, sentences: List[str]) -> int:
        lst = []
        for i in range(len(sentences)):
            a = sentences[i].split()
            lst.append(len(a))
        b = max(lst)
        return b