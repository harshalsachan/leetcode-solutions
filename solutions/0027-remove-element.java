class Solution {
    public int removeElement(int[] ar, int val) {
        int u = 0; boolean bool = false;
        for (int i : ar) {
            if (i == val) {
                bool = true;
                continue;
            }
          if(bool==true){
             ar[u++] = i;
          }
          else{
            u++;
          }
       }
       return u;
    }
}
