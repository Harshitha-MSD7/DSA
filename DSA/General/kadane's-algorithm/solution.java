class Solution {
    public int maxSubArray(int[] nums) {

        //  nums = [2, -2, 5]
        // max = 
        // nums = [-1, -2]  -> -1

        // Kadane's Algorithm
        int max = Integer.MIN_VALUE;
        int sum = 0;

        for(int num : nums){
            sum += num;
            max = Math.max(max, sum);
            if(sum < 0) sum = 0;
        }

        return max;

    }
}