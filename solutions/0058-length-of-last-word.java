class Solution {
    public int lengthOfLastWord(String s) {
    
       int end = s.length() -1; 
       int k = -1; int j  = end ;


        // find the last space
        for(int i = s.length()-1 ; i >= 0 ; i--) {
        if(s.charAt(i) != ' ') {
            j = i ; 
            break;
        }
       }
       
       // find the string begining x
       for(int i = j ; i >=0  ; i--) {
         if(s.charAt(i) == ' ') {
            k = i ; 
            break;
         }
       }
       return j - k;
    }
}
