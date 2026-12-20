class Solution {
    public void moveZeroes(int[] nums) {
        int n = nums.length;
        for(int j=0;j<n-1;j++){
            boolean swapped = false;
        for(int i=0;i<n-1;i++){
            if(nums[i]==0 && nums[i+1]!=0){
                int temp = nums[i];
                nums[i]=nums[i+1];
                nums[i+1]=temp;
                swapped = true;
            }
        }
        if(!swapped){
            break;
        }
        }
    }
}