class Solution {
    public int findCenter(int[][] edges) {
        //BRUTE FORCE
    //     int n = edges.length+1;
    //     int degree[] = new int [n+1];
    //     for(int i=0;i<edges.length;i++)
    //     {
    //         int a = edges[i][0];
    //         int b = edges[i][1];
    //         degree[a]++;
    //         degree[b]++;
    //    }

    //    int max=0;
    //    int center=0;
    //    for(int i=1;i<=n;i++)
    //    {
    //     if(degree[i]>max)
    //     {
    //         max=degree[i];
    //         center=i;
    //     }
    //    }
    //    return center;

   

        int a = edges[0][0];
        int b = edges[0][1];

        int c = edges[1][0];
        int d = edges[1][1];

        if (a == c || a == d) {
            return a;
        }

        return b;
    }
}

    
  