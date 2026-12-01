class Solution {
    public int maxCoins(int[] A) {
        int[] nums = new int[A.length + 2];
        for(int i = 0; i < A.length; i++) nums[i + 1] = A[i];
        nums[0] = nums[nums.length - 1] = 1;

        int[][] dp = new int[nums.length + 2][nums.length + 2];
        for(int i = 0; i < nums.length; i++) dp[i][i] = nums[i];
        for(int l = nums.length - 1; l >= 0; l--){
            for(int  r = 0; r < nums.length; r++){
                for(int i = l + 1; i < r; i ++){
                    dp[l][r] = Math.max(dp[l][r], nums[l] * nums[i] * nums[r] + dp[l][i] + dp[i][r]);
                }
            }
        }

        return dp[0][nums.length - 1]; 

    }
}
