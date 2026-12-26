import java.util.*;
// class Solution {
//     public int minCostClimbingStairs(int[] cost) {
//         int n=cost.length;
//         int ar[]= new int[cost.length+1];
//         Arrays.fill(ar,-1);
//         return Math.min(solve(0, cost,ar), solve(1,cost,ar));
        
        
//     }
//     public int solve(int x, int cost[],int ar[])
//     {
        
//         if(x>=cost.length)
//         return 0;
//         if(ar[x]!=-1)
//         return ar[x];
        
//         int a= cost[x]+solve(x+1,cost,ar);
//         int b= cost[x]+solve(x+2, cost,ar);

//         return ar[x]=Math.min(a,b);
//     }
// }
class Solution
{
    public int minCostClimbingStairs(int[] cost) {
        int n= cost.length;
        if(n==2)
        return Math.min(cost[0], cost[1]);
        
        for(int i=2;i<n;i++)
        {
            cost[i]=cost[i]+Math.min(cost[i-1],cost[i-2]);
        }
        return Math.min(cost[n-1], cost[n-2 ]);
    }

}