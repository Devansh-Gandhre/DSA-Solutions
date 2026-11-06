class Solution:
    def missingNumber(self, nums: List[int]) -> int:
        sum = 0
        for i in range(len(nums) + 1):
            sum += i
        sum_missing = 0
        for i in nums:
            sum_missing += i
        return sum - sum_missing