class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        Boolean [] dp = new Boolean[s.length()];
        
        return solve(s,0,wordDict,dp);
    }
        public boolean solve(String s,int i,  List<String>wordDict,Boolean [] dp){
       
                  if(i==s.length()){
                      return true;
                  } 
                  if(dp[i] != null){
                      return dp[i];
                  }


          for(int j=i+1; j<=s.length(); j++){
            if(wordDict.contains(s.substring(i,j)) && solve(s,j,wordDict,dp)){
              return  dp[i] =  true;
            }
          } 

           return dp[i] =  false;         
    }
}