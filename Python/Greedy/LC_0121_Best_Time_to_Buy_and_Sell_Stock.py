class Solution:
    def maxProfit(self, prices: List[int]) -> int:
        minimum = 0
        profit = 0
        for i in range(1, len(prices)):
            if prices[i] < prices[minimum]:
                minimum = i
            if profit < prices[i] - prices[minimum]:
                profit = prices[i] - prices[minimum]
        return profit