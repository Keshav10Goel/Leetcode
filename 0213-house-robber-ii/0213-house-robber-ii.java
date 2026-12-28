class Solution {
    public int rob(int[] nums) {
        int n=nums.length;
        if(n==1)
        return nums[0];
        else if(n==2)
        return  Math.max(nums[1], nums[0]);
        else
        return Math.max(solve(nums, 0, n-2), solve(nums, 1,n-1));    
    }
    public int solve(int[] nums, int st, int end)
    {
        int n=end-st+1;
        int dp[]=new int[n];
        dp[0]=nums[st];
        dp[1]=Math.max(nums[st], nums[st+1]);
        for(int i=2;i<n;i++)
        {
            dp[i]=Math.max(dp[i-1], (dp[i-2]+nums[st+i]));  
        }
        return dp[n-1];


    }

}