class Solution {
    public int pivotIndex(int[] nums) {
        int sum = 0;
        int totalsum = 0;
        for(int i = 0; i < nums.length; i++){
            totalsum += nums[i];
        }
        for(int i = 0; i < nums.length; i++){
            if(totalsum - nums[i] == sum * 2){
                return i;
            }
            else{
                sum += nums[i];
            }
        }
        return -1;
    }
}