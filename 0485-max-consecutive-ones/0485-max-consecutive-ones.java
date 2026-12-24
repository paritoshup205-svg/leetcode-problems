class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int n = nums.length;
        int maxOne = 0;
        int count=0;
        for(int i=0;i<n;i++){
            if(nums[i]==1){
                count++;
                maxOne = Math.max(maxOne, count);
            } else {
               count =0;
             }
        }
        if(maxOne<count){return count;}
        else return maxOne;
    }
}