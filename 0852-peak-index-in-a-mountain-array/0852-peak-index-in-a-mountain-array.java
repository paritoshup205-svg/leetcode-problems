class Solution {
    public int peakIndexInMountainArray(int[] nums) {
         int low=1,high=nums.length-2;
         int n = nums.length-1;
         int var = -1;
        while(low<=high){
            int mid = (low+high)/2;
            if(nums[mid]>nums[mid+1]&&nums[mid]>nums[mid-1]){
                var = mid;
                break;
            } else if(nums[mid]<nums[mid+1]&&nums[mid]>nums[mid-1]){
                low = mid+1;
            }
            else high = mid-1;
        }
        return var;
    }
}