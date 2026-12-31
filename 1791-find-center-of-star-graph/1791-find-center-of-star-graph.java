class Solution {
    public int findCenter(int[][] edges) {
        int n = edges.length+1;
        int degree[] = new int [n+1];
        for(int i=0;i<edges.length;i++)
        {
            int a = edges[i][0];
            int b = edges[i][1];
            degree[a]++;
            degree[b]++;
       }

       int max=0;
       int center=0;
       for(int i=1;i<=n;i++)
       {
        if(degree[i]>max)
        {
            max=degree[i];
            center=i;
        }
       }
       return center;
    }
}