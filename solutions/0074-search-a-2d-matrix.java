class Solution {
    public boolean searchMatrix(int[][] mat, int target) {
        int row = mat.length;
        int col = mat[0].length;
       
        int end = row*col-1; // total elements 
        int start=0;

        while(start<=end) {
            int mid = start + (end-start)/2;
            int i = mid / col; int j = mid % col;

            if(mat[i][j] == target) {
                return true;
            }
            else if(mat[i][j] < target) {
               start = mid +1;
            }
            else {
                end = mid-1;
            }
        }
        return false;
    }
}
