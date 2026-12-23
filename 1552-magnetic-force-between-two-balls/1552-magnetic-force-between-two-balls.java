class Solution {
    public int maxDistance(int[] position, int m) {
        /*
        TTTT'T'FFFF - Upper bound
        */
        int n = position.length;
        Arrays.sort(position);
        int left = 1;
        int right = position[n-1] - position[0];

        while(left < right){
            int mid = left + (right - left + 1) /2;

            if(isPossible(position, mid, m)){
                left = mid;
            }
            else{
                right = mid - 1;
            }
        }

        return left;

    }

    private boolean isPossible(int[] nums, int minForce ,int m){

        int lastPlaced = nums[0];
        m--;

        for(int position : nums){
            if(Math.abs(lastPlaced - position) >= minForce){
                lastPlaced = position;
                m--;
                if(m==0) return true;
            }
        }
        

        return false;    
    
    }
}