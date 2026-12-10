class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int k = 0 ;
        // Step 1 :- Find the maximum value of k that can be required
        for(int pile : piles) {
            k = Math.max(k,pile);
        }

        //Now our speed can be between 1 to K which is minumum required to finish the task
        int start = 1 , end = k , ans = k;
        while(start<= end) {
            int mid = start + (end-start)/2;
            if(TotalHours(piles,mid) <= h) {
                ans = mid ; 
                end = mid-1;
            }
            else {
                start = mid + 1;
            }    
        }
        return ans;

    }
    public long TotalHours(int piles [] , int speed) {
        long totalHours = 0 ; 
        for(int pile : piles) {
            totalHours += ( pile+speed-1 ) / speed ;
        }
        return totalHours;
    }
}
