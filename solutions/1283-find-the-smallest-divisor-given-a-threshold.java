class Solution {
    public int smallestDivisor(int[] nums, int threshold) {
        int maxDiv = 0 ;

        for(int num : nums) {
           if(num>maxDiv){
            maxDiv = num;
           }
        }

        int start = 1 ,  end = maxDiv ; int smallestDivisor = maxDiv;

        while(start<=end) {
            int mid = start + (end-start)/2;
    
            if(isValid(nums,mid,threshold)) {
                smallestDivisor = mid;
                end = mid -1;
            } else {
                start = mid + 1;
            }
        }
        return smallestDivisor;
    }
    private boolean isValid(int nums[],int divisor,int threshold){
        int sum = 0;
        for(int num : nums) {
            sum += (num+divisor-1)/divisor;
            if(sum>threshold) {
                return false;
            }
        }
        return true;
    }
}
