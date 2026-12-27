class Solution {
    public boolean validPath(int n, int[][] edges, int source, int destination) {
            if(source == destination){
                return true;
            }
        Queue<Integer>q = new LinkedList<>();
        ArrayList<ArrayList<Integer>>ans = new ArrayList<>();

        boolean  [] visited  = new boolean[n];
        Arrays.fill(visited,false);
       

       for(int i=0; i<n; i++){
        ans.add(new ArrayList<>());
       } 

       int i = 0;
       while(i<edges.length){
        int u = edges[i][0];
        int v = edges[i][1];
              i++;

           ans.get(u).add(v);
           ans.get(v).add(u);
       } 
         q.offer(source);
         visited[source] = true;
       while(!q.isEmpty()){
        int node  = q.poll();
        for( i = 0; i<ans.get(node).size(); i++){
              int neighbour = ans.get(node).get(i);
            if(!visited[neighbour]){
                q.offer(neighbour);
                visited[neighbour] = true;
            }
        }
       }
  

  
       return visited[destination];
    }
}