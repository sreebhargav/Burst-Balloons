class Solution {

    int[][] memo;
    int[] arr;

    public int maxCoins(int[] nums) {
        int n = nums.length;
                                        // Add 1 at both ends to avoid boundary issues
        arr = new int[n + 2];
        arr[0] = arr[n + 1] = 1;
        for (int i = 1; i <= n; i++) arr[i] = nums[i - 1];

        memo = new int[n + 2][n + 2];

        return dfs(0, n + 1);
    }

                                                     // dfs(left, right) returns max coins from bursting balloons in (left, right)
    private int dfs(int left, int right) {
        if (left + 1 == right) return 0; // No balloons in between

        if (memo[left][right] != 0) return memo[left][right];

        int best = 0;

                                                       // Choose k as the last balloon to burst in (left, right)
        for (int k = left + 1; k < right; k++) {
            int coins = dfs(left, k) + dfs(k, right) + arr[left] * arr[k] * arr[right];

            best = Math.max(best, coins);
        }

        memo[left][right] = best;
        return best;
    }
}
