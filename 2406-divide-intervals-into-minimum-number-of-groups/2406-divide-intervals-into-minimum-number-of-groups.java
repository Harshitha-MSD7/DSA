class Solution {
    public int minGroups(int[][] intervals) {
        /*
        
        Example:
        [[5,10],[6,8],[1,5],[2,3],[1,10]]
        [[1,5],[1,10],[2,3],[5,10],[6,8]]

        Groups:
        [1,5],[6,8]
        [1,10]
        [2,3],[5,10]

        1. Sort them based on the start time (tiebreaker end time)
        2. We have all the intervals to start of 
        3. Pick the first one andput it in a group
        3. Next pich the element with the starting value smallest-greater (if you do a linear search since we sorted it will take care of this) and add that to the same group 
        4. Continue doing this till we reach the end of the array
        5. group 1 done repeat the process util no more intervals are left
        6. Number of outer loop or the number of groups will be the answer

        This is Brute Force appriach requiring 0(n^2) TC
        
        */
        // heap -> [1,5,7] (endind values of the group)
        // Sorting based on start time

        Arrays.sort(intervals, (a,b) -> Integer.compare(a[0], b[0]));

        PriorityQueue<Integer> q = new PriorityQueue<>();

        for(int[] interval : intervals){

            if(!q.isEmpty() && interval[0] > q.peek()) q.poll();
            
            q.offer(interval[1]);
        }

        return q.size();

    }
}