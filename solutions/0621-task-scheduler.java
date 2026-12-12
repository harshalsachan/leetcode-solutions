class Solution {
    public int leastInterval(char[] tasks, int n) {

      int[] freq = new int[26];
      for(char task : tasks){
        freq[task - 'A']++;
      }  

      int maxFreq = 0;
      for(int f : freq) {
        maxFreq = Math.max(maxFreq ,f);
      }

      int maxCount = 0;
      for(int f: freq) {
        if(f == maxFreq) {
            maxCount++;
        }
      }

      int partCount = maxFreq + ( maxFreq -1 ) * n + maxCount  - 1 ;

      return Math.max(tasks.length , partCount);
    }
}
/**
        lets make freq map (here order doesnt matter)
        A - 3 times(k = 3)
        B - 4 times

        if n == 0 then any order interval = 7
        if n == 1 then for A_A_A            min req = 5
                       for B_B_B_B          min req = 7  
        if n == 2 then for A__A__A          min req = 7   = k + (k-1)*n = k + kn - n  = k(n+1) - n ;
                       for B__B__B__B       min req = 10

                       my calculation is correct just add maxCount - 1;
                       but for others lets see A and B have to be together min space ?????
         */
