class Solution {
     int idx = 0; 
    public int kthSmallest(TreeNode root, int k) {
        
        return inorder(root,k);
    }
    public int inorder(TreeNode root , int k ){
     if(root == null){
         return -1;
     }    
     
        int left =  inorder(root.left,k);
        
         if(left != -1){
               return left;
         }
         
         idx++;
     
       if(k == idx){
           return root.val;
       }
       
       
             return inorder(root.right,k);
       
    }
}