class Solution {
    public int search(int[] nums, int target) {
        int start = 0 , end = nums.length-1 ;
         return search(nums , target , start , end);
    }

    public int search(int []nums , int target , int start , int end) {
            if(start > end) return -1;

            int mid = start + (end-start)/2;

            if(nums[mid]==target) {
                return mid;
            }

            if(nums[mid]>=nums[start]){
                if(nums[start]<=target&& target<nums[mid]){
                    return search(nums,target,start , mid-1);
                } else{
                      return search(nums,target,mid+1 , end);
                }
               
            } else {
                 if(nums[mid]<target&& target<=nums[end]){
                   return search(nums,target,mid+1 , end);
                   } else{
                  return search(nums,target,start , mid-1);
                   } 
            }
    }

}
