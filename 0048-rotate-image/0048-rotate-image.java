class Solution {
    public void rotate(int[][] matrix) {
        int ln = matrix.length;
        int temp;

        // transpose
        for(int i =0;i<ln;i++){
            for(int j=0;j<=i;j++){
                temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }
        
        // rotate
        for(int i=0;i<ln;i++){
            for(int j=0;j<ln/2;j++){
                temp = matrix[i][j];
                matrix[i][j] = matrix[i][ln-1-j];
                matrix[i][ln-1-j] = temp;
                
            }
        }
    }
}