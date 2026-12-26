class Solution {
    public boolean checkPerfectNumber(int num) {
        boolean Perfectno = false;
        int sum=0;
        for(int i=1;i<=num-1;i++){
            if(num%i==0){
                sum+=i;
            }
        }
        if(sum == num){
            Perfectno = true;
        }
        return Perfectno;
    }
}