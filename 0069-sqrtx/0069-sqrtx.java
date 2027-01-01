class Solution {
    public int mySqrt(int x) {
        int lo = 0,hi=x;
        int root = 0;
        while(lo<=hi){
            int mid = (lo+hi)/2;
            if((long)mid*mid==x){
                root = mid;
                break;
            }
            else if((long)mid*mid>=x){
                root = mid-1;
                hi = mid-1;
            } else{
                root = mid;
                 lo = mid+1;
            }
        }
        return root;
    }
}