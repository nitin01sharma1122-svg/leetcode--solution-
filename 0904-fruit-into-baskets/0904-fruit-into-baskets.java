class Solution {
    HashMap<Integer,Integer>map = new HashMap<>();
    public int totalFruit(int[] fruits) {
       return count(fruits,2);
    }
    public int count(int []fruits,int k){
          int l = 0;
           int maxlength = 0;
       for(int r=0; r<fruits.length; r++){

        map.put(fruits[r],map.getOrDefault(fruits[r],0)+1);
             if(map.size()<=k){
                maxlength = Math.max(maxlength,r-l+1);
        }
            while(map.size()>k){
                map.put(fruits[l],map.get(fruits[l])-1);
                if(map.get(fruits[l]) == 0){
                    map.remove(fruits[l]);
                }
                 l++;
            } 
       }
         return maxlength;
    }
}