class Solution {
    public int findKthLargest(int[] nums, int k) {
         //saare elements ko add krte chle jao 
        /*
        kya hoga ?? 
        element of till k filled normally with smallest on top
        then 
        remove the smallest and add the next one if it is larger
        */
        
       PriorityQueue<Integer> minHeap = new PriorityQueue<>();

       for(int num : nums) {
         minHeap.offer(num);
         if(minHeap.size() > k) {
            minHeap.poll();
         }
       }
       return minHeap.peek();
    }
}
