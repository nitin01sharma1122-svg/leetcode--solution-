class Solution {
    public int longestOnes(int[] nums, int k) {
           int l=0;
        int maxnum = 0;
        int count = 0;
    for(int r = 0; r<nums.length;r++){  
             if(nums[r]==0){
                count++;
             }
        while(count>k){
            if(nums[l]==0){
              count --;
          } 
             l++; 
            }
              if(count<=k){
        maxnum = Math.max(maxnum,r-l+1);  
             }
        }

    
       return maxnum;

    }
}