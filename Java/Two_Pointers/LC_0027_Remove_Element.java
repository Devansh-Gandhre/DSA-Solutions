class Solution {
    public int removeElement(int[] nums, int val) {
        int j = nums.length - 1;
        for(int i = 0; i < nums.length; i++){
            if(nums[i] == val){
                nums[i] = -1;
                if(nums[j] != -1 && nums[j] != val){
                    int temp = nums[j];
                    nums[j] = nums[i];
                    nums[i] = temp;
                    j--;
                }
                else if(nums[j] == val){
                    int temp = nums[j];
                    nums[j] = nums[i];
                    nums[i] = temp;
                    j--;
                    i--;
                }
            }
        }
        int k = 0;
        for(int i = 0; i < nums.length; i++){
            if(nums[i] != -1){
                k++;
            }
        }
        return k;
    }
}