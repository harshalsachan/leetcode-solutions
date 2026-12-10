class Solution {
    public boolean searchMatrix(int[][] a, int target) {
        int rows = a.length;
        int cols = a[0].length;
        int i = 0; int j = cols-1;
        while(i<rows && j>=0) {
            if(target<a[i][j]){
                j--;
            }
            else if (target > a[i][j]){
                i++;
            }
            else {
                return true;
            }
        } 
       
        return false;
    }
}
