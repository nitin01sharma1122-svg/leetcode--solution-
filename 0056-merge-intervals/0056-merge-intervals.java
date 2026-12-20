class Solution {
    public int[][] merge(int[][] intervals) {
        
         Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));
   ArrayList<int[]>ans = new ArrayList<>();
        int start = intervals[0][0];
       int lastfinish = intervals[0][1];
       for(int i=1; i<intervals.length;i++){
        if(lastfinish>=intervals[i][0]){
            lastfinish = Math.max(lastfinish,intervals[i][1]);
        }else{
            ans.add(new int[]{start,lastfinish});
            start = intervals[i][0];
            lastfinish = intervals[i][1];
        }
       }  ans.add(new int[]{start,lastfinish});
   
           return ans.toArray(new int [ans.size()][]);
    }
}
