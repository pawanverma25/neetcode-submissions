class Solution {
    private int f(int []nums, int l, int r, int [][] dp){
        if(l == r) return nums[l];

        if(dp[l][r] != -1) return dp[l][r];
        int ans = 0;
        for(int i = l + 1; i < r; i ++){
            ans = Math.max(ans, nums[l] * nums[i] * nums[r] + f(nums, l, i, dp) + f(nums, i , r, dp));
        }
        return dp[l][r] = ans;
    }
    public int maxCoins(int[] A) {
        int[] nums = new int[A.length + 2];
        for(int i = 0; i < A.length; i++) nums[i + 1] = A[i];
        nums[0] = nums[nums.length - 1] = 1;

        int[][] dp = new int[nums.length + 2][nums.length + 2];
        for(int []row : dp) Arrays.fill(row, -1);

        return f(nums, 0, nums.length - 1, dp); 

    }
}
