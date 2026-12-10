class Solution {
    public int[] searchRange(int[] nums, int target) {
       int result[] = new int[]{-1,-1};
        result[0] = binarySearch(nums,target,false);
       if(result[0]==-1){
        return result;
       }
       else{
         result[1] = binarySearch(nums,target,true);
         return result;
       }
    }

    public int binarySearch(int[] nums,int target,boolean firstBound) {
       int start = 0 , mid = 0 , end = nums.length-1;
       boolean found = false;int ans=-1;
        while(start<=end) {
            mid = start + (end-start)/2;
            if(target<nums[mid]){
               end = mid-1;
            }
            else if (target>nums[mid]) {
                start = mid+1;
            }
            else{
                found=true;
                ans=mid;
                if(!firstBound){
                    end = mid-1;
                }
                else{
                    start = mid+1;
                }
            }
        } 
        return ans;
    }
}
