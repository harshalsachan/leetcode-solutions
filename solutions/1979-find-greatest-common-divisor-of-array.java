class Solution {
    public int findGCD(int[] nums) {
        int len = nums.length;
        int min = nums[0] ;
        int max = nums[len-1];

        for(int i : nums) {
            if( i > max) {
                max = i;
            } else if (i < min) {
                min = i ;
            }
        } 

        return gcd(min,max) ;
    }

    public int gcd(int a , int b) {
        if(b == 0 )  return a ;   
        return gcd(b, a % b);     
    }
 
}
