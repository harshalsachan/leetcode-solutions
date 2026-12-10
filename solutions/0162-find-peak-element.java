class Solution {
    public int findPeakElement(int[] ar) {
        int n = ar.length;

        int start = 0 , end = n-1;
        while(start<end) {
            int mid = start + (end - start)/2;
          //if decreasing go on left else go on right 
          if(ar[mid]>ar[mid+1]){
            end = mid;
          } else {
            start = mid + 1;
          }
        }
        return start;
    } 
}
