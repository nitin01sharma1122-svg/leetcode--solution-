class Solution {
       HashSet<Integer> set  = new HashSet<>(); 
          
    public boolean findTarget(TreeNode root, int k) {
          
          if(root == null){
             return false;
          }
          int sum  = k-root.val;
          if(set.contains(sum)){
              return true;
          }
           
           set.add(root.val);

        boolean left  = findTarget(root.left,k);
        boolean right = findTarget(root.right,k);

          return left||right;
    }
}