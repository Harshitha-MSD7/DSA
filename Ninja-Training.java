// Problem Link: https://takeuforward.org/practice/dsa/ninja's-training?category=2d-dp&source=strivers-a2z-dsa-sheet&sidebar=0&tab=problem&solution=memoization
// MEMOIZATION SOLUTION - OPTIMIZED RECURSIVE SOLUTION
class Solution {
    public int ninjaTraining(int[][] points) {
/*
    - n days training schedule
    - Each day -> running, stealth, fighting
    - Same activity cannot be done in 2 consecutive days

    Example 1:

     10 40 70
     20 50 80
     30 60 90

     10 + 50 + 30 = 90
     10 + 50 + 90 = 150
     10 + 80 + 30 = 120
     10 + 80 + 60 = 150
     40 + 20 + 60 = 120
     40 + 20 + 90 = 150
     40 + 80 + 30 = 150
     40 + 80 + 60 = 180
     70 + 20 + 60 = 150
     70 + 20 + 90 = 180
     70 + 50 + 30 = 150
     70 + 50 + 90 = 210 -> MAXIMUM

    Let me think of a recursive Solution (writing my thoughts down)
    - In the first row we have three choices to make
    - In each subsequent row we have two choices to make excluding the index that was choosen in the prev row
    - so in the recursive solution we need to have an inner loop that will call each of these three options while giving the prev col choosen day so we can avoid it and this has to be passed in as the parameter
    - base case will we when we reach the end of the row so we return the maximum 
    - we have to track the maximum so that when the first recrsion ends we will have the absolute maximum value

*/
        int[][] memo = new int[points.length][4]; 

        for(int[] row : memo){
            Arrays.fill(row, -1);
        }

        // Get the number of days
        int days = points.length;
        
        // Return the maximum points
        return func(days - 1, 3, points, memo);
    }

        /* Recursive function to calculate the 
    maximum points for the ninja training*/
    private int func(int day, int last, int[][] points, int[][] memo) {        

        // Base case
        if (day == 0) {
            int maxi = 0;
        
            /* Calculate the maximum points for the first day
            by choosing an activity different from last one*/
            for (int i = 0; i < 3; i++) {
                if (i != last) {
                    maxi = Math.max(maxi, points[0][i]);
                }
            }
            // Return the maximum points for the first day
            return maxi;
        }

        if(memo[day][last] != -1){
            return memo[day][last]; 
        }

        // Initialize max points for the current day
        int maxi = 0;
        
        // Iterate through activities for the current day
        for (int i = 0; i < 3; i++) {
            if (i != last) {
                /* Calculate the points for the current activity
                and add it to the maximum points obtained so far */
                int activity = points[day][i] + func(day - 1, i, points, memo);
                maxi = Math.max(maxi, activity);
            }
        }

        memo[day][last] = maxi;

        // Return the maximum points for the current day
        return memo[day][last];
    }
}
