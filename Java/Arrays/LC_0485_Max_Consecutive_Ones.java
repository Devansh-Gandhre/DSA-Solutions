class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int count_1 = 0;
        int streak = 0;
        for(int i = 0; i < nums.length; i++){
            if(nums[i] != 0){
                count_1++;
            }
            else if(nums[i] == 0){
                count_1 = 0;
            }
            if(streak < count_1){
                streak = count_1;
            }
    }
    return streak;
}
}