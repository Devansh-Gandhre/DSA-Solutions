class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        ArrayList<Integer> arr = new ArrayList<>();
        for(int i = 0; i < nums.length; i++){
            int a = Math.abs(nums[i]);
            if(nums[a - 1] > 0){
                nums[a - 1] *= -1;
            }
        }
        for(int i = 0; i < nums.length; i++){
            if(nums[i] > 0){
                arr.add(i + 1);
            }
        }
        return arr;
    }
}