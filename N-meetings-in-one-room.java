/*
PROBLEM STATEMENT:

Given one meeting room and N meetings represented by two arrays, start and end, where start[i] represents the start time of the ith meeting and end[i] represents the end time of the ith meeting, determine the maximum number of meetings that can be accommodated in the meeting room if only one meeting can be held at a time. A meeting starting at the same time another meeting ends is considered overlapping.

Example 1:
Input : Start = [1, 3, 0, 5, 8, 5] , End = [2, 4, 6, 7, 9, 9]

Output : 4

Explanation : The meetings that can be accommodated in meeting room are (1,2) , (3,4) , (5,7) , (8,9).

Example 2:
Input : Start = [10, 12, 20] , End = [20, 25, 30]

Output : 1

Explanation : Given the start and end time, only one meeting can be held in meeting room.

Problem Link: https://takeuforward.org/practice/dsa/n-meetings-in-one-room?source=strivers-a2z-dsa-sheet&category=scheduling-and-interval-problems&sidebar=0

*/

// My Solution

class Solution {
    public int maxMeetings(int[] start, int[] end) {

       int n = start.length;
       int[][] meetings = new int[n][2];
       
       // Sorting based on the end time and also aligning the start time accordingly

       for(int i = 0; i<n; i++){
           meetings[i][0] = start[i];
           meetings[i][1] = end[i]; 
       }

       Arrays.sort(meetings, (a,b) -> Integer.compare(a[1], b[1])); 

       boolean[] done = new boolean[n];
     
       int lastEnd = -1; 
       int count = 0;


       for(int i = 0; i<n; i++){
           if(meetings[i][0] > lastEnd){
               count++; 
               lastEnd = meetings[i][1];
           } 
       }


       return count; 
    }
}
