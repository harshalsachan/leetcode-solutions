class Solution {
    public int maxArea(int[] height) {
        int left = 0; 
        int right = height.length - 1;
        int maxWater = 0;
        
        while (left < right) {
            int leftHeight = height[left];
            int rightHeight = height[right];
            
            // Calculate current water
            int water = Math.min(leftHeight, rightHeight) * (right - left);
            if (water > maxWater) {
                maxWater = water;
            }
            
            // Optimization: Skip all inner lines that are shorter or equal
            if (leftHeight < rightHeight) {
                while (left < right && height[left] <= leftHeight) {
                    left++;
                }
            } else {
                while (left < right && height[right] <= rightHeight) {
                    right--;
                }
            }
        }
        return maxWater;
    }
}
