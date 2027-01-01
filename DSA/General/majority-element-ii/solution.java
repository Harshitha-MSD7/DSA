class Solution {
    public List<Integer> majorityElementTwo(int[] nums) {
        int element1 = Integer.MIN_VALUE;
        int element2 = Integer.MIN_VALUE;
        int count1 = 0;
        int count2 = 0;

        for(int i = 0; i<nums.length; i++){
            if(element1 == nums[i]){
                count1++;
            }
            else if(element2 == nums[i]){
                count2++;
            }
            else if(count1 == 0){
                element1 = nums[i];
                count1 = 1;
            }
            else if(count2 == 0){
                element2 = nums[i];
                count2 = 1;
            }
            // nums[i] does not eqauls to element1 and element2
            else{
                count1--;
                count2--;
            }
        }

        List<Integer> res = new ArrayList<>();

        int c1 = 0;
        int c2 = 0;
        for(int num : nums){
            if(num == element1) c1++;
            if(num == element2) c2++;
        }

        int majority = (nums.length/3) + 1;

        if(c1 >= majority) res.add(element1);
        if(c2 >= majority) res.add(element2);

        return res;

    }
}