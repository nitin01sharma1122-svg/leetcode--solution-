class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int length = 0;
        int sum = 0;
        int l = 0;
        int minlen = Integer.MAX_VALUE;
        for(int r=0; r<nums.length; r++){
             sum += nums[r];  
        while(sum>=target){
            sum -= nums[l];
             length = r-l+1;
           minlen = Math.min(length,minlen);  
              l++;  
        }
         
}
     return minlen == Integer.MAX_VALUE ? 0 : minlen;

    }
}