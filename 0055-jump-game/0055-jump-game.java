class Solution {
    public boolean canJump(int[] nums) {
        Boolean []dp = new Boolean[nums.length]; 
      return solve(nums,0,dp);  
    }
    public boolean solve(int[]nums,int idx, Boolean[]dp){
     
            if(idx == nums.length-1){
                return true;
            }
            if(dp[idx] != null){
                return dp[idx];
            }

        for(int i= 1; i<=nums[idx]; i++){
           if(solve(nums,i+idx,dp)){
           return   dp[idx] = true;
           } 
        } 

        return dp[idx] = false; 
    }
     
}