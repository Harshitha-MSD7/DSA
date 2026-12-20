// Problem: Aggressive Cows (Maximin BS on answer pattern)
// Platform: TUF+
// Contest: N/A
// Rating/Difficulty: N/A
// Language: Java
// Verdict: Accepted
// URL: https://takeuforward.org/practice/dsa/aggressive-cows?category=faqs&source=strivers-a2z-dsa-sheet&sidebar=0&tab=problem&solution=binary-search
// Solved on: 2026-12-20T19:39:34.363Z

class Solution {
    public int aggressiveCows(int[] nums, int k) {
        // nums -> denotes the position of stalls
        // k -> # of aggressiveCows
        // Assign stalls to k cows -> minimum distance between any two cows is maximum possible
        // MAXIMIN BS PATTERN
        // [T,T,T,T,T,T,F,F,F]

        Arrays.sort(nums);

        int len = nums.length;

        int left = 0;
        int right = nums[len-1]-nums[0];

        // Binary search on upper bound
        while(left < right){
            int mid = left + (right - left + 1) / 2;

            if(isPossible(nums, mid, k)){
                left = mid;
            }
            else{
                right = mid - 1;
            }

        }

        return left;


    }

    // With the given integer as minDisatance, is it possible to accomodate k number of cows in the nums array?

    // nums = [0, 3, 4, 7, 9, 10], minDisatance = 3, k = 4

    private boolean isPossible(int[] nums, int minDistance, int k){
        // Will keep track of the stall last cow was placed at
        int lastPos = nums[0];
        // Putting first cown in the first stall (greedy)
        k--;

        // Edge case: Where we only have one cow to place
        if(k==0) return true;

        for(int i = 1; i<nums.length; i++){

            // Can place a cow
            if(nums[i] - lastPos >= minDistance){
                k--;
                lastPos = nums[i];
            }
            
            if(k==0) return true;
        }

        return false;
    }
}
