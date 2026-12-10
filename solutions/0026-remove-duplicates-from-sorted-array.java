class Solution {
    public int removeDuplicates(int[] ar) {
        int u = 0;
        for (int i : ar) {
            if (i == ar[u]) {
                continue;
            }
           ar[++u] = i;
       }
       return u+1;
    }

}
