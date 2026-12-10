class Solution {
    public int[] plusOne(int[] digits) {
        int len = digits.length;
        int end = len -1 ;
        digits[end]++;
        // it could bee 10 or others 

        // next element se loop start krte h
        // check if previous element:- element += prv/10 then prv/=10
        for(int i = end-1 ; i >=0 ; i--) {
            digits[i] += digits[i+1] / 10;
            digits[i+1] %= 10;
        }

        // ab 0th index could be 10 or other 
        // if 10 then size = len+1;
        // copy all elements 

        int size = len + digits[0] / 10; // len or len+1 
        int[] newA =  new int[size];
        
        for(int i = size -1 ; i >=0 && end >= 0; i--) {
            newA[i] = digits[end--] ;
        }

        // now either the 0 th element filled or needed to be checked

        if(size >= 2 && newA[1] == 10) {
            newA[0] = 1;
            newA[1] = 0;
        }

        return newA;

    }
}
