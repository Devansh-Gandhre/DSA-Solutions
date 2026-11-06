class Solution:
    def kidsWithCandies(self, candies: List[int], extraCandies: int) -> List[bool]:
        lst = []
        for i in candies:
            result = i + extraCandies >= max(candies)
            lst.append(result)
        return lst