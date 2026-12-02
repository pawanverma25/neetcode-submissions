class Solution {
    private int f(String s, String p, int i, int j, int [][]dp){
        if(i > s.length() || j > p.length()) return 0;
        if(i == s.length() && j == p.length()) return 1;
        if(j == p.length()) return 0;

        if(dp[i][j] != -1) return dp[i][j];

        if(j < p.length() - 1 && p.charAt(j + 1) == '*') return dp[i][j] = f(s, p, i, j + 2, dp) == 1 ? 1 : ((i < s.length() && s.charAt(i) == p.charAt(j)) || p.charAt(j) == '.') && f(s, p, i + 1, j, dp) == 1 ? 1 : 0;
        else if(p.charAt(j) == '.' || (i < s.length() && s.charAt(i) == p.charAt(j))) return dp[i][j] = f(s, p, i + 1, j + 1, dp);
        return dp[i][j] = 0;
    }
    public boolean isMatch(String s, String p) {
        int[][] dp = new int [s.length() + 1][p.length() + 1];
        for(int []row : dp) Arrays.fill(row, -1);
        return f(s, p, 0, 0, dp) == 0 ? false : true;
    }
}
