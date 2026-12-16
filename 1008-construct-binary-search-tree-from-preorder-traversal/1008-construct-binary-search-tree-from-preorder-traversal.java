class Solution {
    public TreeNode bstFromPreorder(int[] preorder) {
        return BST(preorder,0,preorder.length-1);   
    }
    public TreeNode BST(int[]preorder, int start , int end){
           
           if(start>end){
               return null;
           }

           TreeNode root = new TreeNode(preorder[start]);
             int i = start+1;
         while(i<=end && preorder[i]<root.val)
                i++;
         root.left = BST(preorder,start+1,i-1);
         root.right = BST(preorder,i,end);

              
          return root;  
    }
}