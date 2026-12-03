class Solution {
    public int pivotIndex(int[] nums) {
        for (int i = 0; i < nums.length; i++) {
            if (isPivotIndex(i, nums)) {
                return i;
            }
        }
        return -1;
    }

    private boolean isPivotIndex(int index, int[] nums) {
        int leftSum = 0;
        for (int j = 0; j < index; j++) {
            leftSum += nums[j];
        }

        int rightSum = 0;
        for (int j = index + 1; j < nums.length; j++) {
            rightSum += nums[j];
        }

        return leftSum == rightSum;
    }
}