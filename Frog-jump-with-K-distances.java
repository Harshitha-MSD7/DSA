// Frog jump with K distances
// Problem Link: https://takeuforward.org/practice/dsa/frog-jump-with-k-distances?category=1d-dp&source=strivers-a2z-dsa-sheet&sidebar=0
class Solution {
    public int frogJump(int[] heights, int k) {

        int n = heights.length;
        int[] dp = new int[n];
        int dp[0] = 0;

        for(int i = 1; i<n; i++){
            dp[i] = Integer.MAX_VALUE;
        }


        for(int i = 0; i < n; i++){
            for(int j= i+1; j <= (i+k); j++){
                // Range check
                if(j<n){
                    dp[j] = Math.min(dp[j], dp[i] + Math.abs(heights[i] - heights[j]));
                }
            }
        }

        return dp[n-1];
    }
}
