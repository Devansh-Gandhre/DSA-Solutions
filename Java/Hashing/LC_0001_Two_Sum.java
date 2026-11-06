class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> m = new HashMap<>();
        int arr[] = new int[2];
        for(int i = 0; i < nums.length; i++){
            int val = target - nums[i];
            if(m.containsKey(val)){
                arr[0] = m.get(val);
                arr[1] = i;
                return arr;
            }
            else{
                m.put(nums[i], i);
            }
        }
        return new int[2];
    }
}