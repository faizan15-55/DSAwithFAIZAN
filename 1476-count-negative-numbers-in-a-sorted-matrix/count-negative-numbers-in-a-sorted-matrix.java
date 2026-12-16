class Solution {
   public static int countNegatives(int[][] grid) {
      int count = 0;
      int rowSt = 0;
      int colSt = grid[0].length -1;

      while (rowSt < grid.length && colSt >=0){
          if(grid[rowSt][colSt] < 0){
              count +=grid.length -rowSt;
              colSt--;
          }
          else {
              rowSt++;
          }

      }
      return count;
    }
}