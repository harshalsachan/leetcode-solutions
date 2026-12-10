class Solution {
    public int majorityElement(int[] nums) {
       int n = nums.length;
       if(n<3){
        return nums[0];
       }
       int var=nums[0],count=0;
       for(int i = 0;i<n;i++){
          if(count==0){
            var=nums[i];
            count++;
          }
          else if(nums[i]==var){
            count++;
          }
          else{
            count--;
          }
        }
       
     return var;
}
}
