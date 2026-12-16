import java.util.HashMap;

class Solution {
    int firstRepeated(int arr[], int n) {
        // code here
        HashMap<Integer, Integer>map = new HashMap<>();
        for(int i = 0; i < arr.length; i++){
            if(map.containsKey(arr[i])){
                int temp = map.get(arr[i]);
                temp += 1;
                map.replace(arr[i], temp);
            }
            else{
                map.put(arr[i], 1);
            }
        }
        for(int i = 0; i < arr.length; i++){
            if(map.get(arr[i]) > 1){
                return i + 1;
            }
        }
        return -1;
    }
}
