class Solution {
    public List<Integer> sequentialDigits(int low, int high) {

        List <Integer> num = new ArrayList<>();
    for(int i = 1 ; i <= 9 ; i++ ) {
        int seq = i ;
         while(seq <= high) {
            if(seq >= low) {
                num.add(seq);
            }
            if(seq % 10 == 9) {
                    break;
                }
            
            int f = seq % 10 +1;
            seq = seq*10 + f ;  
        }
    }
    num.sort(null);
    
        return num;
    }
   
}
