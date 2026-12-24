// Problem: Magnetic Force Between Two Balls
// Platform: leetcode
// Rating/Difficulty: Medium
// Language: java
// Verdict: Accepted
// URL: https://leetcode.com/problems/magnetic-force-between-two-balls/
// Solved on: 2026-12-24T01:56:40.096Z

class Solution {
    public int maxDistance(int[] position, int m) {
        int n = position.length;
        Arrays.sort(position);
        int left = 1;
        int right = position[n-1] - position[0];

        while(left < right){
            int mid = left + (right - left + 1) / 2;

            if(isPossible(position, mid, m)){
                left = mid;
            }
            else{
                right = mid - 1;
            }
        }

        return left;
    }

    private boolean isPossible(int[] nums, int minForce, int m){
        int lastPlaced = nums[0];
        m--;

        for(int position : nums){
            if(Math.abs(lastPlaced - position) >= minForce){
                lastPlaced = position;
                m--;

                if(m == 0) return true;
            }
        }

        return false;
    }
}