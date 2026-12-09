class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
       
        int rowSt = 0;
   int colSt = matrix[0].length - 1;

        while (rowSt < matrix.length && colSt >= 0) {
            if(matrix[rowSt][colSt] == target) {
                return true;
            }
            if(matrix[rowSt][colSt] < target) {
                rowSt++;
            } else {
                colSt--;
            }

        }
        return false;
    
    }
}