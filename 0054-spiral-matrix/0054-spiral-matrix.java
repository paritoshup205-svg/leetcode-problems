class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
       int n = matrix.length;      
       int m = matrix[0].length;  
        int fc = 0,fr = 0 , lc = m-1 , lr = n-1;
        ArrayList<Integer> arr = new ArrayList<>();
        while(fc<=lc&&fr<=lr){
            for(int j=fc;j<=lc;j++){
                arr.add(matrix[fr][j]);
            }fr++;
            if(fc>lc||fr>lr) break;

            for(int i=fr;i<=lr;i++){
                arr.add(matrix[i][lc]);
            }lc--;
            if(fc>lc||fr>lr) break;

            for(int j=lc;j>=fc;j--){
                arr.add(matrix[lr][j]);
            }lr--;
            if(fc>lc||fr>lr) break;

            for(int i=lr;i>=fr;i--){
                arr.add(matrix[i][fc]);
            }fc++;
            if(fc>lc||fr>lr) break;
        } 
        return arr;
    }
}