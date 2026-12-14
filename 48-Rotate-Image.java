class Solution {
    static void revers(int []matrix){
        int j = matrix.length-1;
        int i =0;
        while(i<j){
            int temp = matrix[i];
            matrix[i]= matrix[j];
            matrix[j]=temp;
            i++;
            j--;
        }
    }
    public void rotate(int[][] matrix) {
        int n = matrix.length;
        for(int i=0;i<n-1;i++){
            for(int j =i+1;j<n;j++){
                int temp = matrix[i][j];
                matrix[i][j]=matrix[j][i];
                matrix[j][i]=temp;
            }
        }
        for(int i =0;i<n;i++){
          revers(matrix[i]);
        }
    }
}