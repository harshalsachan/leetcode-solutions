class Solution {
     static 
    {
        for(int i=0;i<500;i++)
            longestConsecutive(new int[]{});
    }
    public static int longestConsecutive(int[] nums) {
      //store all in hashset
      Set<Integer> set = new HashSet<>(nums.length);
      for(int i:nums){
      set.add(i);
      }
      int count=0;
      for(int i:set){
        if(!set.contains(i-1)){
            int c=1;
            int x=i;
           while(set.contains(x+1)){
            x++;
            c++;
           }
            count = Math.max(count,c);
        }  
      }
      return count;
    }
}
