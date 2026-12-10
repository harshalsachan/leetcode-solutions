class Solution{
    public int rob(int[] nums){
        if(nums == null || nums.length == 0) return 0;

        int p2 = 0; // Max sum up to the element before last (i-2)
        int p1 = 0; // Max sum up to the previous element (i-1)
        for(int num : nums){
            int curr = Math.max(p1,p2+num);
            p2 = p1;
            p1 = curr;
        }
        return p1;
    }
}
