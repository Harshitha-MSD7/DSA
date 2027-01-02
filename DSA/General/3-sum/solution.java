class Solution {
    public List<List<Integer>> threeSum(int[] nums) {

       List<List<Integer>> res = new ArrayList<>();

        if(nums.length < 3) return res;

        Arrays.sort(nums);
        int n = nums.length;

        // i -> first 
        for(int i = 0; i < n-2; i++){
            if(i > 0 && nums[i] == nums[i-1]) continue;
            int first = nums[i];
            // left -> second
            int left = i+1;
            int right = n-1;

            while(left < right){
                int sum = first + nums[left] + nums[right];
                if(sum == 0){
                    // vaild
                    List<Integer> triplet = new ArrayList<>();
                    Collections.addAll(triplet, first, nums[left],  nums[right]);
                    res.add(triplet);
                    int lastLeft = nums[left];
                    int lastRight = nums[right];
                    while(lastLeft == nums[left] && left < n-1){
                        left++;
                    }

                    while(lastRight == nums[right] && right > left){
                        right--;
                    }
                    
                    
                }
                else if(sum < 0){
                    left++;
                }
                else right--;
            }
        }

        return res;

    }
}