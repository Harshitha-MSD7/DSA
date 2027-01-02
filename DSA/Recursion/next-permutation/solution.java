class Solution {
    public void nextPermutation(int[] nums) {

        int n = nums.length;

        for(int i = n-1; i > 0; i--){
            // Time to replace nums[i-1] with the smallest greater element in the right
            if(nums[i-1] < nums[i]){
                // start another traversal from right to left and as soon as you find an element greater that the surrent number swap
                int smallestGreater = n-1;
                while(nums[smallestGreater] <= nums[i-1]){
                    smallestGreater--;
                }
                int temp = nums[i-1];
                nums[i-1] = nums[smallestGreater];
                nums[smallestGreater] = temp;
                reverse(nums, i, n-1);
                return;
            }
        }

        reverse(nums, 0, n-1);
    }

        // 3 5 2 6 3 5 7 8 9 4 1 

        // Reverses elements from 'start' (inclusive) to 'end' (inclusive)
        public static void reverse(int[] arr, int start, int end) {
            while (start < end) {
                int temp = arr[start];
                arr[start] = arr[end];
                arr[end] = temp;
                start++;
                end--;
            }
        }


    
}