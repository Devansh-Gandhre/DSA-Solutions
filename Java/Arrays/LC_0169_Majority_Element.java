class Solution {
    public int majorityElement(int[] nums) {
     HashMap<Integer, Integer> map = new HashMap<>();   
     for(int i = 0; i < nums.length; i++){
        if(!map.containsKey(nums[i])){
            map.put(nums[i], 1);
        }
        else{
            int temp = map.get(nums[i]);
            map.replace(nums[i], temp + 1);
        }
     }   
     int s = nums.length;
     for(int i = 0; i < nums.length; i++){
        if(map.get(nums[i]) > (s/2))
        return nums[i];
     }
     return -1;
    }
}