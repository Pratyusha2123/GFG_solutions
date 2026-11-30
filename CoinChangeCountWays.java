class CoinChangeCountWays {
    public static int count(int[] coins, int sum) {
        if (sum < 0) {
            return 0;
        }
        if (sum == 0) {
            return 1;
        }
        if (coins == null || coins.length == 0) {
            return 0;
        }

        int[] dp = new int[sum + 1];
        dp[0] = 1;

        for (int coin : coins) {
            if (coin <= 0) {
                continue;
            }
            for (int i = coin; i <= sum; i++) {
                dp[i] += dp[i - coin];
            }
        }

        return dp[sum];
    }

    public static void main(String[] args) {
        int[] coins1 = {1, 2, 3};
        System.out.println(count(coins1, 4)); 

        int[] coins2 = {2, 5, 3, 6};
        System.out.println(count(coins2, 10)); 

        int[] coins3 = {5, 10};
        System.out.println(count(coins3, 3)); 
    }
}