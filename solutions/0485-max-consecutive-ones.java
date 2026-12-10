class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int max = 0;
        int count = 0; 
        
        for (int num : nums) {
            if (num == 1) {
                count++;
            } else {
                // Only update max when the streak of 1s ends
                if (count > max) {
                    max = count;
                }
                count = 0;
            }
        }
        
        // Final check in case the array ends with a streak of 1s
        return count > max ? count : max; 
    }
}
