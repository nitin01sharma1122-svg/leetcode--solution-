class Solution {
    HashMap<Integer,Integer>map = new HashMap<>();
    public TreeNode constructFromPrePost(int[] preorder, int[] postorder){
       for(int i=0; i<postorder.length; i++){
        map.put(postorder[i],i);
       } 

       return build(preorder,postorder,0,preorder.length-1,0,postorder.length-1);

    }
       public TreeNode build(int [] preorder, int [] postorder, int preStart, int preEnd,int postStart, int postEnd){
                  if(preStart>preEnd){
                    return null;
                  }
        TreeNode root  = new TreeNode(preorder[preStart]);
          if(preStart == preEnd){
               return root;
          }
        int rootleft = preorder[preStart+1];
        int idx = map.get(rootleft);

        int size = idx-postStart+1;

         root.left =   build(preorder,postorder,preStart+1,preStart+size,postStart,idx);
          root.right = build(preorder, postorder,
                           preStart + size + 1, preEnd,
                           idx + 1, postEnd - 1);

            return root;

    }
}  