class Solution {
    public boolean isMonotonic(int[] nums) {
        int j = nums.length - 1;
        if(nums.length <= 1){
            return true;
        }
        int a = 0;
        while(nums[a] == nums[a + 1]){
        a++;
        if(a == j){
            return true;
        }
        }
        if(nums[a] <= nums[a + 1]){
            for(int i = 0; i < j; i++){
                if(nums[i] > nums[i + 1]){
                    return false;
                }
            }
        }
        if(nums[a] >= nums[a + 1]){
            for(int i = 0; i < j; i++){
                if(nums[i] < nums[i+1]){
                    return false;
                }
            }
        }
        return true;
    }
}