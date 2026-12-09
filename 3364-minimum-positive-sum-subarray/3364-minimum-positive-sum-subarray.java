class Solution {
    // l = 2 and r = 5
    // valid sizes are 2 , 3, 4, 5
    public int minimumSumSubarray(List<Integer> nums, int l, int r) {
        int minSum = Integer.MAX_VALUE;

        int n = nums.size();

        // Window length
        for(int windowLength = l; windowLength<=r ; windowLength++){

            for(int i = 0; i <= n-windowLength; i++){
                int sum = 0;
                for(int j = i; j < i+windowLength; j++){
                    // calculating window sum
                    sum += nums.get(j);
                }
                if(sum > 0) minSum = Math.min(minSum, sum);

            }

        }
        if(minSum == Integer.MAX_VALUE) return -1;
        return minSum;

    }
}