// Problem: Frog Jump
// Platform: TUF+
// Contest: N/A
// Rating/Difficulty: N/A
// Language: Java
// Verdict: Accepted
// URL: 
// Solved on: 2026-12-26T04:58:21.428Z

class Solution {
    public int frogJump(int[] heights) {

       //  heights = [2, 1, 3, 5, 4] 

       int n = heights.length;

       if(n==1) return 0;

       // dp[i] -> the min energy to get to the ith step
       int[] dp = new int[n];

        // Base case
        dp[0] = 0;
        dp[1] = Math.abs(heights[1] - heights[0]);

        for(int i = 2; i < n; i++){
            int oneStep = dp[i-2] + Math.abs(heights[i-2]-heights[i]);
            int twoStep = dp[i-1] + Math.abs(heights[i-1] - heights[i]);
            dp[i] = Math.min(oneStep, twoStep);
        }


       return dp[n-1]; 
    }
}