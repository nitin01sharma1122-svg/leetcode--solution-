class Solution {
    public boolean isValidBST(TreeNode root) {
        return build(root,Long.MIN_VALUE,Long.MAX_VALUE);
    }
       public boolean build(TreeNode root,long low, long high){

        if(root == null){
            return true;
        }

          if(root.val<=low ||  root.val>=high){
               return false;
          }
       boolean left =   build(root.left,low,root.val);
      boolean  right =  build(root.right,root.val,high);

        return left&&right;
    }
}