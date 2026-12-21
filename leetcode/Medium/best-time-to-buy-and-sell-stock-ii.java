// Problem: Best Time to Buy and Sell Stock II
// Platform: leetcode
// Rating/Difficulty: Medium
// Language: java
// Verdict: Accepted
// URL: https://leetcode.com/problems/best-time-to-buy-and-sell-stock-ii/
// Solved on: 2026-12-21T15:39:07.771Z

class Solution {
    public int maxProfit(int[] prices) {
        // prices = [7,6,4,3,1]

        int profit = 0;

        int lastBought = prices[0];
        
        for(int price : prices){
            // increasing
            if(price > lastBought) profit += price - lastBought;
            lastBought = price;
        }

        return profit;

    }
}