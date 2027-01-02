class Solution {
    public void sortZeroOneTwo(int[] nums) {

        int leftPtr = 0;
        int rightPtr = nums.length - 1;
        int i = 0;

        while(i <= rightPtr){
            if(nums[i] == 0){
                nums[i] = nums[leftPtr];
                nums[leftPtr] = 0;
                leftPtr++;
                i++;
            }
            else if(nums[i] == 1) i++;
            else{
                nums[i] = nums[rightPtr];
                nums[rightPtr] = 2;
                rightPtr--;
            }
        }
    }
}