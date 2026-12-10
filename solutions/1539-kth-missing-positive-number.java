class Solution {
    public int findKthPositive(int[] arr, int k) {
        int end = arr.length-1;
        int start = 0;
        while (start <= end) {
            int mid = start + (end - start) /2;

            int missing = arr[mid]-(mid+1);
            
            if(missing<k) {
                start = mid + 1;
            } else {
                end = mid -1 ;
            }
        }
        return k + end + 1;
    }
}
