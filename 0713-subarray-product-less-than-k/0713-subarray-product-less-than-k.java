class Solution {
    public int numSubarrayProductLessThanK(int[] nums, int k) {
        // [10,5,2,1,6]

        if(k <= 1) return 0;

        int left = 0;
        int product = 1;
        int res = 0;

        for(int right = 0; right<nums.length; right++){
            product *= nums[right];
            while(product >= k && left <= right){
                product /= nums[left];
                left++;
            }
            
            res += right - left + 1;
        }

        return res;

    }
}