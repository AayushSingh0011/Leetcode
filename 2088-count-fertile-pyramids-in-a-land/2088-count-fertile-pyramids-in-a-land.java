
class Solution {

    public int countPyramids(int[][] grid) {

        int m = grid.length;
        int n = grid[0].length;

        int[][] dp = new int[m][n];
        int ans = 0;

        // 1. Count normal pyramids (bottom to top)
        for (int i = m - 1; i >= 0; i--) {

            for (int j = 0; j < n; j++) {

                if (grid[i][j] == 1) {

                    int left = (j > 0) ? dp[i + 1 < m ? i + 1 : i][j - 1] : 0;
                    int center = (i + 1 < m) ? dp[i + 1][j] : 0;
                    int right = (i + 1 < m && j + 1 < n) 
                                ? dp[i + 1][j + 1] : 0;

                    if (i + 1 < m && j > 0 && j + 1 < n) {
                        dp[i][j] = 1 + Math.min(left,
                                         Math.min(center, right));
                    } else {
                        dp[i][j] = 1;
                    }

                    ans += dp[i][j] - 1;
                }
            }
        }

        // 2. Count inverse pyramids (top to bottom)
        dp = new int[m][n];

        for (int i = 0; i < m; i++) {

            for (int j = 0; j < n; j++) {

                if (grid[i][j] == 1) {

                    if (i > 0 && j > 0 && j + 1 < n) {

                        int left = dp[i - 1][j - 1];
                        int center = dp[i - 1][j];
                        int right = dp[i - 1][j + 1];

                        dp[i][j] = 1 + Math.min(left,
                                         Math.min(center, right));

                    } else {
                        dp[i][j] = 1;
                    }

                    ans += dp[i][j] - 1;
                }
            }
        }

        return ans;
    }
}
