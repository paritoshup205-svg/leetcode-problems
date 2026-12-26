class Solution {
    public boolean isPalindrome(int x) {
        int z = x;
        int y =0;
        if(x < 0) {
            return false;
        }
        boolean palindrome = false;
         while(x != 0) {
            int ld = x % 10;
            y = y * 10 + ld;
            x /= 10;
        }
        if(y==z){
            palindrome = true;
        }
        return palindrome;
    }
}