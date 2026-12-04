class Solution {
    public void setZeroes(int[][] matrix) {
    boolean[] check = new boolean[matrix.length];
    boolean[] check2 = new boolean[matrix[0].length];
        for(int i = 0; i < matrix.length; i++){
            for(int j = 0; j < matrix[0].length; j++){
                if(matrix[i][j] == 0){
                    check[i] = true;
                    check2[j] = true;
                }
            }
        }
        for(int i = 0; i < matrix.length; i++){
            for(int j = 0; j < matrix[0].length; j++){
                if(check[i] || check2[j]){
                    matrix[i][j] = 0;
                }
            }
        }
    }
}