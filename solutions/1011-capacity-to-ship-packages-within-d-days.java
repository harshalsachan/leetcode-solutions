class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int maxW = 0 ;
        int minW = Integer.MIN_VALUE;

        for(int weight : weights) {
          maxW += weight;
          if(weight>minW) {
            minW = weight;
          }
        }

        int start = minW ,  end = maxW ; int leastWeight = maxW;

        while(start<=end) {
            int mid = start + (end-start)/2;
    
            if(isValid(weights,days,mid)) {
                leastWeight = mid;
                end = mid -1;//now check smaller weight
            } else {
                start = mid + 1;
            }
        }
        return leastWeight;
    }
    private boolean isValid(int weights[],int days,int shipWeight){
        int ship = 0; int noOfship = 0;
        for(int weight : weights) {
            ship += weight;

            if(ship > shipWeight) {
                noOfship++;
                ship = weight ;
            }
            
        }
        if(days > noOfship) return true;
        return false;
    }
}
