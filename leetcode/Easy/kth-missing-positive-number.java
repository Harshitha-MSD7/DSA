// Problem: Kth Missing Positive Number
// Platform: leetcode
// Rating/Difficulty: Easy
// Language: java
// Verdict: Accepted
// URL: https://leetcode.com/problems/kth-missing-positive-number/
// Solved on: 2026-12-20T17:13:05.437Z

class Solution {
    public int findKthPositive(int[] arr, int k) {

        int n = arr.length;
        int ptr = 0;
        int i = 1;

        while(k > 0){
            if(ptr < n && i == arr[ptr]){
                ptr++;
            }
            else{
                k--;
            }
            i++;
        }

        return i-1;
    }
}