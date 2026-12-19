class Solution {
    public int findPeakElement(int[] nums) {

        int n = nums.length;
       
       if(n == 1) return 0;
       if(nums[0] > nums[1]) return 0;
       if(nums[n-1] > nums[n-2]) return n-1;

       int left = 1;
       int right = nums.length-2;

       for(int i = 1; i<n-1; i++){
           int mid = left + (right - left) / 2;
           if(nums[mid] > nums[mid+1] && nums[mid-1] < nums[mid]) return mid;
           else if(nums[mid-1] < nums[mid] && nums[mid] < nums[mid+1]){
               left = mid + 1;
           }
           else{
               right = mid - 1;
           }
       }

       return -1;
      
     }
}