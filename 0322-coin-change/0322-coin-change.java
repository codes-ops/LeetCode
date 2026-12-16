class Solution {
    static int func(int i,int amount,int[] arr,int[][] dp){
        // int[][] dp = new int[101][101];
        if(amount==0){
            return 0;
        }
        if(amount <0 || i>=arr.length){
            return Integer.MAX_VALUE;
        }
        if(dp[i][amount]!=-1){
            return dp[i][amount];
        }
        int c1 = func(i, amount - arr[i], arr, dp);
        if (c1 != Integer.MAX_VALUE) {
            c1 = 1 + c1;
            }
        int c2 = func(i+1,amount,arr,dp);
        dp[i][amount] = Math.min(c1,c2);
        return dp[i][amount];
    }
    public int coinChange(int[] coins, int amount) {
        int n = coins.length;
        int[][] dp = new int[n][amount + 1];
        for (int i=0;i<n;i++) {
            Arrays.fill(dp[i], -1);
        }
        int ans = func(0, amount, coins, dp);

        if (ans == Integer.MAX_VALUE) {
            return -1;
        }
        return ans;

    }
}


