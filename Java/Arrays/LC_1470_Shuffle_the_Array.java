class Solution {
    public int[] shuffle(int[] nums, int n) {
        int j = n;
        int a = 0;
        int arr[] = new int[nums.length];
        for(int i = 0; i < n; i++){
            arr[a] = nums[i];
            arr[a + 1] = nums[j];
            j++;
            a += 2;
        }
        return arr;
    }
}