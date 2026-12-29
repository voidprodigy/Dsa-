class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int size = 1 << n;
        int[] pre = new int[n];

        
        for (int[] e : edges) {
            pre[e[1]] |= (1 << e[0]);
        }

        int[] dp = new int[size];
        Arrays.fill(dp, -1);

        dp[0] = 0;

        for (int mask = 0; mask < size; mask++) {
            if (dp[mask] == -1) continue;

            int pos = Integer.bitCount(mask) + 1;

            for (int i = 0; i < n; i++) {
               
                if ((mask & (1 << i)) != 0) continue;

               
                if ((pre[i] & mask) == pre[i]) {
                    int newMask = mask | (1 << i);

                   int profit = dp[mask] + (int) score[i] * pos;

                    dp[newMask] = Math.max(dp[newMask], profit);
                }
            }
        }

        return dp[size - 1];
    }
}