class Solution {
   public int minPathSum(int[][] grid) {
        int [][]dp = new int[grid.length][grid[0].length];
        for(int i=0; i<grid.length;i++){
            Arrays.fill(dp[i],-1);
        }
        return solve(grid,grid.length-1,grid[0].length-1,dp);
    }                
        private int solve(int[][]grid,int i, int j,int[][]dp){
             
             if(i<0 || j<0){
                return Integer.MAX_VALUE;
             }
            if(i==0 && j==0){
              return grid[0][0];
            }
            if(dp[i][j]!= -1){
                return dp[i][j];
            }
           

      int up   = solve(grid,i-1,j,dp);
      int left = solve(grid,i,j-1,dp);
      
      return  dp[i][j] =  grid[i][j]+Math.min(up,left);

    }
}