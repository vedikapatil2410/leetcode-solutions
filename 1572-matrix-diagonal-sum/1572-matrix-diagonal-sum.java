class Solution {
    public int diagonalSum(int[][] mat) {
        int sum=0;
        int m=mat.length;
        int i=0;
        int n=mat[i].length;
        for(i=0;i<m;i++){
            sum=sum+mat[i][i]+mat[i][m-i-1];
            if(i==m-i-1){
                sum=sum-mat[i][i];
            }
        }
        return sum;
    }
}