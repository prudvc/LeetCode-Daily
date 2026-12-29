class Solution {

    private int[] memo=new int[1<<22];

    private int solve(int mask,int n,int[] id,int[][] adj,int[] scr)
    {
        if(mask == (1<<n)-1) return 0;

        if(memo[mask] != -1) return memo[mask];

        int pos=Integer.bitCount(mask)+1;
        int best=0;

        for(int i=0;i<n;i++)
        {
            if((mask & (1<<i)) !=0 ) continue;

            if(id[i] != 0) continue;

            int[] children=adj[i];

            for(int child:children)
            {
                id[child]--;
            }

                best=Math.max(best,scr[i]*pos+solve(mask |(1<<i),n,id,adj,scr));

            for(int child:children)
            {
                id[child]++;
            }
            
        }
        return memo[mask]=best;
    }


    public int maxProfit(int n, int[][] edges, int[] score) 
    {

        int[] od=new int[n];   // outdegree;
        int[] id=new int[n];   // indegree;

        for(int[] e:edges)
        {
            od[e[0]]++;
            id[e[1]]++;
        }

        int[][] adj=new int[n][];

        for(int i=0;i<n;i++)
        {
            adj[i]=new int[od[i]];
        }

            int[] fill=new int[n];

            for(int[] e:edges)
            {
                int u=e[0];
                int v=e[1];
                adj[u][fill[u]++]=v;
            }
          
          Arrays.fill(memo,-1);

          return solve(0,n,id,adj,score);
        
    }
}


// okay 80%
// codewithmik