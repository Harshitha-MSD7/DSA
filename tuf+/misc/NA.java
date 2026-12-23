// Problem: Book Allocation Problem
// Platform: TUF+
// Contest: N/A
// Rating/Difficulty: N/A
// Language: Java
// Verdict: Accepted
// URL: https://takeuforward.org/practice/dsa/book-allocation-problem?category=faqs&source=strivers-a2z-dsa-sheet&sidebar=0&ai=true
// Solved on: 2026-12-23T05:36:28.912Z

class Solution {
    public int findPages(int[] nums, int m) {
        // Maximin BS
        // FFFFF'T'TTT

        if (nums.length < m) return -1;

        int left = 0;
        int right = 0;
        int sum = 0;

        for(int num : nums){
            left = Math.max(left, num);
            sum += num;
        }

        right = sum;

        while(left < right){

            int mid = left + (right - left)/2;

            if(isPossible(nums, mid, m)){
                right = mid;
            }
            else{

                left = mid + 1;
            }

        }

        return left;

    }

    private boolean isPossible(int[] nums, int maxPages, int numStudents){
        int students = 1;
        int sum = 0;

        for(int num : nums){
            sum += num;

            if(sum >maxPages){
                sum = num;
                students++;
            }
        }

        if(students <= numStudents) return true;
        return false;

    }
}