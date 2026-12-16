class Solution {
    static int func(int i,int amount,int[] arr,int sum,int[][] dp){
        if(sum==amount){
            return 1;
        }
        if(sum > amount || i>=arr.length){
            return 0;
        }
        if(dp[i][sum]!= -1){
            return dp[i][sum];
        }
        int c1 = func(i,amount,arr,sum+arr[i],dp);//take
        int c2 = func(i+1,amount,arr,sum,dp);// not take

        dp[i][sum] = c1 + c2;
        return dp[i][sum];
    }
    public int change(int amount, int[] coins) {
        int n = coins.length;
        int[][] dp = new int[n + 1][amount + 1];
        for (int i=0;i<=n;i++) {
            Arrays.fill(dp[i], -1);
        }
        int ans = func(0,amount,coins,0,dp);
        return ans;
    }
}


