import java.util.ArrayList;
class Solution {
    public void setZeroes(int[][] matrix) {
        int m=matrix.length;
        int n=matrix[0].length;
        //array list for rows
        ArrayList<Integer> list1=new ArrayList<>();
        //array list for columns
        ArrayList<Integer> list2=new ArrayList<>();
        
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(matrix[i][j]==0){
                    list1.add(i);
                    list2.add(j);
                }
            }
        }
        for(int t:list1){
        for(int k=0;k<n;k++){
        matrix[t][k]=0;
        }
        }
        for(int t:list2){
        for(int k=0;k<m;k++){
        matrix[k][t]=0;
        }
        }
    }
}