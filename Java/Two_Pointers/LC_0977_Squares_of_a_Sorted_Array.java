class Solution {
    public int[] sortedSquares(int[] nums) {
        int j = nums.length - 1;
        int i = 0;
        int arr[] = new int[nums.length];
        int k = arr.length - 1;
        for(int w = 0; w < nums.length; w++){
            nums[w] = nums[w] * nums[w];
        }
        while (i != j){
            if(nums[i] > nums[j]){
                arr[k] = nums[i];
                i++;
                k--;
            }
            else{
                arr[k] = nums[j];
                j--;
                k--;
            }
        }
        arr[k] = nums[i];
        return arr;
    }
}