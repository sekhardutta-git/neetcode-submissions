class Solution {
    public int coinChange(int[] coins, int amount) {
        int[] dp = new int[amount + 1];
        Arrays.fill(dp,amount+1);
         dp[0] = 0;
         for(int i = 1; i<=amount ; i++){
            int minCoin = dp[i];
             for(int coin :coins){
                  if(i >= coin){
                     int remAmount = i-coin;
                     minCoin = Math.min(minCoin,dp[remAmount]+1);
                  }
             }
             dp[i] = minCoin;
         }
         return dp[amount] == amount+1 ? -1 : dp[amount];
    }

    /**
        int result ;
    public int coinChange(int[] coins, int amount) {
         result = Integer.MAX_VALUE;
           dfs(coins,0,amount,0);
        return result == Integer.MAX_VALUE ? -1 : result;
    }

    private void dfs(int[] coins,int i,int amount,int coin){
 if(amount == 0){
        result = Math.min(result,coin);
        return;
    }
        if(i>=coins.length || amount < 0 || coin>result){
           return;
        }
   

dfs(coins,i,amount-coins[i],coin+1);// include current
dfs(coins,i+1,amount,coin);// exclude current

    }
    **/
}
