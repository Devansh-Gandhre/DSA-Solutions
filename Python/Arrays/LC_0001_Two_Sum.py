class Solution:
    def twoSum(self, nums: List[int], target: int) -> List[int]:
        for i, value in enumerate(nums):
            for j, q in enumerate(nums):
                if i != j and value + q == target:
                    return[i, j]