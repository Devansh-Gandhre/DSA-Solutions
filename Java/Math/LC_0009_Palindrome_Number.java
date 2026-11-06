class Solution {
    public boolean isPalindrome(int x) {
        long temp = x;
        long result = 0;
        if(x >= 0){
        while(temp != 0){
            long digit = temp % 10;
            result = (result * 10) + digit;
            temp /= 10;
        }
        if(result == x){
            return true;
        }
        else{
            return false;
        }
        }
        else{
            return false;
        }
    }
}