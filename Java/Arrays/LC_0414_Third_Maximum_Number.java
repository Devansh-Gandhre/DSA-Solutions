class Solution {
    public int thirdMax(int[] nums) {
            long largest = Long.MIN_VALUE;
            long largest2 = Long.MIN_VALUE;
            long largest3 = Long.MIN_VALUE;
        for(int i = 0; i < nums.length; i++){
            if(nums[i] > largest){
            largest3 = largest2;
            largest2 = largest;
            largest = nums[i];
    }
         else if(nums[i] > largest2 && nums[i] != largest){
            largest3 = largest2;
            largest2 = nums[i];
    }
        else if(nums[i] > largest3 && nums[i] != largest && nums[i] != largest2){
            largest3 = nums[i];
       }
    }
    if(largest3 != Long.MIN_VALUE){
        return (int) largest3;
    }
    else{
        return (int) largest;
    }
  }
}