class Solution{
    public int shortestPathBinaryMatrix(int[][] grid) {
          int  n = grid.length;
          int  m = grid[0].length;
           int [] nr = {-1,-1,-1,0,0,1,1,1};
            int [] nc = {-1,0,1,-1,1,-1,0,1}; 
          if(grid[0][0] == 1 ||  grid[n-1][m-1] == 1){
                return -1;
          }

       Queue<int[]>queue = new LinkedList<>();

          queue.offer(new int[]{0,0});
            grid[0][0] = 1; 
            int count  = 1;
           while(!queue.isEmpty()){
         
           int size = queue.size();
            
           for(int j=0; j<size; j++){
            int [] current  = queue.poll();

              int r  =  current[0];
               int c  = current[1];
            if( r == n-1 && c == m-1){
                  return count;
            }

            for(int i=0; i<8; i++){
                int newrow = r+nr[i];
                int newcol = c+nc[i];


                if(newrow>= 0 && newrow<n && newcol>= 0 && newcol<m && grid[newrow][newcol] == 0){
                      grid[newrow][newcol] = 1;
                    queue.offer(new int[]{newrow,newcol});
                     
                }
            }

           }
              count++;
           }      
        return -1;
    }
}