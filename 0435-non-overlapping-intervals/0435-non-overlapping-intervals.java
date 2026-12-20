class Solution {
    public int eraseOverlapIntervals(int[][] interval){  
    
        Arrays.sort(interval, (a, b) -> a[1] - b[1]);

       int lastfinish = interval[0][1];
          int count = 0;
       for(int i=1;i<interval.length;i++){
        if(lastfinish <= interval[i][0]){
           lastfinish = interval[i][1];
        }
          else{
            count++;
          }
       }

       return count;
    }
}