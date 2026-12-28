class Solution {
    int maxSum;
     int []dp;
     
    public int maxSubArray(int[] nums) {
        dp  = new int[nums.length];
        Arrays.fill(dp,Integer.MIN_VALUE);
        int  maxSum = Integer.MIN_VALUE;
        for (int i = 0; i<nums.length; i++) {
            maxSum = Math.max(maxSum, ans(nums, i));
        }
      
     return  maxSum;
      
    }
   private int  ans(int []nums, int idx){

          if(idx == 0){
              return dp[idx] = nums[idx]; 
          }
      if(dp[idx] != Integer.MIN_VALUE){
          return dp[idx];
      }
    

    

     int take = nums[idx]+ans(nums,idx-1);
     int skip = nums[idx];

           return dp[idx] =  Math.max(take,skip);
            
    }
}