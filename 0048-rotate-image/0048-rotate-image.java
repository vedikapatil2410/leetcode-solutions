class Solution {
    public void rotate(int[][] matrix) {

        int m=matrix.length;
        int[][] duplicate=new int[m][m];
        for(int l=0;l<m;l++){
            for(int n=0;n<m;n++){
                duplicate[l][n]=matrix[l][n];
            }
        }
        int i=0;
        int j=m-1;
        for(i=0;i<m;i++){
            for(int k=0;k<m;k++){
            matrix[k][j]=duplicate[i][k];
            }
            j--;
        }
    }
}