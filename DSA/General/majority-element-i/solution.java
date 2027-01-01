class Solution {
    public int majorityElement(int[] nums) {
        
        int lastSeen = nums[0];
        int numLastSeen = 0;

        for(int num : nums){
            if(num != lastSeen){
                numLastSeen--;
                if(numLastSeen == 0){
                    lastSeen = num;
                    numLastSeen++;
                }
            }
            else numLastSeen++;
        }

        return lastSeen;


    }
}