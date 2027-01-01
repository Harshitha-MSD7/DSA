class Solution {
    // [-1,10,0,-2,-3]
    // product -1
    // max -1
    // when it becomes +ve 2 possibilites one is inf I include this negative number it can become positive in the future by another negative number which is good but also there could be no negative number in the fure and in that case just including the positive number as the subarray will be better so I have 2 paths to choose when I get a negative number
    public int maxProduct(int[] nums) {
        int prefix = 1;
        int suffix = 1;
        int n = nums.length;
        int max = Integer.MIN_VALUE;

        for(int i = 0; i < nums.length; i++){
            prefix *= nums[i];
            suffix *= nums[n-i-1];
            max = Math.max(max, Math.max(suffix, prefix));
            if(prefix == 0) prefix = 1;
            if(suffix == 0) suffix = 1;
        }

        return max;
    }
}