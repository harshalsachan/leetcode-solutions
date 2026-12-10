class Solution {
    public int findMin(int[] nums) {
        int start = 0, end = nums.length-1;
       int min = Integer.MAX_VALUE;
        while(start<=end){
            int mid = start + (end -start)/2;
            if(nums[mid]<min){
                min = nums[mid];
            }
            if(nums[start]<=nums[mid]) {
                //check range
                if(nums[start]<min){
                    min=nums[start];
                }
                //no matter min is here or not we need to check right side
                start = mid + 1;
            }
            else {
                //check the left side as we need to recheck
                end = mid -1;
            }
        }
        return min;

    }
}
