class Solution {
    private int f(String s, String p, int i, int j, int [][]dp){
        if(i == s.length() && j == p.length()) return 1;
        if(i > s.length() || j >= p.length()) return 0;

        if(dp[i][j] != -1) return dp[i][j];

        boolean condition1 = ((i < s.length() && s.charAt(i) == p.charAt(j)) || p.charAt(j) == '.');

        if(j < p.length() - 1 && p.charAt(j + 1) == '*') return dp[i][j] = f(s, p, i, j + 2, dp) == 1 ? 1 : condition1 && f(s, p, i + 1, j, dp) == 1 ? 1 : 0;
        else if(condition1) return dp[i][j] = f(s, p, i + 1, j + 1, dp);
        return dp[i][j] = 0;
    }
    public boolean isMatch(String s, String p) {
        boolean[][] dp = new boolean[s.length() + 2][p.length() + 1];
        dp[s.length()][p.length()] = true;
        for(int i = s.length(); i >= 0; i--){
            for(int j = p.length() - 1; j >= 0; j--){

                boolean condition1 = ((i < s.length() && s.charAt(i) == p.charAt(j)) || p.charAt(j) == '.');

                if(j < p.length() - 1 && p.charAt(j + 1) == '*') dp[i][j] = dp[i][j + 2] || (condition1 && dp[i + 1][j]);
                else dp[i][j] = condition1 && dp[i + 1][j + 1];
            }
        }
        return dp[0][0];
    }
}
