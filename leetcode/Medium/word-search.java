// Problem: Word Search
// Platform: leetcode
// Rating/Difficulty: Medium
// Language: java
// Verdict: Accepted
// URL: https://leetcode.com/problems/word-search/
// Solved on: 2027-01-01T17:39:24.601Z

class Solution {
    private final int[][] directions = {{0,1},{0,-1},{1,0},{-1,0}};
    public boolean exist(char[][] board, String word) {
        int n = board.length;
        int m = board[0].length;

        boolean[][] visited = new boolean[n][m];

        for(int row = 0; row < n; row++){
            for(int col = 0; col < m; col++){
                if(helper(board, word, row, col, n, m, 0)){
                    return true;
                }
            }
        }

        return false;

    }
    /*
    private boolean helper(char[][] board, String word, boolean[][] visited, int row, int col, int n, int m){
        char[] arr = word.tocharArray();
        // Queue -> [row, col, index]
        Queue<int[]> q = new Queue<>();

        if(board[row][col] != arr[0]){
            return false;
        }

        // Start a traversal
        q.offer(new int[]{row, col, 1});
        visited[row][col] = true;

        if(arr.length == 1) return true;

        while(! q.isEmpty()){
            int[] cur = q.poll();
            int r = cur[0];
            int c = cur[1];
            int idx = cur[2];

            // with in the bounds and we have thxt word
            for(int[] dir : directions){
                int newRow = r + dir[0];
                int newCol = c + dir[1];

                if(newRow > 0 || newRow < n || newCol > 0 || newCol < m || board[newRow][newCol] == arr[idx]){
                    idx++;
                    if(idx == arr.length) return true;
                    q.add(new int[]{newRow, newCol, idx});
                    visited[newRow][newCol] = true;
                    
                }

            }

        }
        return false;

        
    }
    */
    private boolean helper(char[][] board, String word, int row, int col, int n, int m, int index){
        if(index == word.length()) return true;

        if(row < 0 || row >= n || col < 0 || col >= m || board[row][col] != word.charAt(index)){
            return false;
        }
        char temp = board[row][col];
        board[row][col] = '#';
        for(int[] dir : directions){
            int nr = row + dir[0];
            int nc = col + dir[1];
            if(helper(board, word, nr, nc, n, m, index + 1)){
                return true;
            }
        }
        board[row][col] = temp;
        return false;
    }
}
    
