class Solution {
    public int[] findPeakGrid(int[][] mat) {

        int left = 0;
        int right = mat[0].length-1;
        int row = 0;

        while(left < right){
            int mid = left + (right - left) / 2;
            // finding the max in this col
            int colMax = 0;
            for(int i = 0; i<mat.length; i++){

                if(mat[i][mid] > colMax){
                    colMax = Math.max(colMax, mat[i][mid]);
                    row = i;
                }
            }
            // checking for left and right
            if(colMax < mat[row][mid+1]){
                left = mid + 1;
            }
            else{
                right = mid;
            }
        }

        int maxRow = 0;
        int max = 0;
        for(int i = 0; i<mat.length; i++){
            if(mat[i][left] > max){
                max = Math.max(max, mat[i][left]);
                maxRow = i;
            }
        }

        return new int[]{maxRow,left};
    }
}