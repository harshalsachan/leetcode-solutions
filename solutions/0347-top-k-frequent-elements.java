import java.util.*;

class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> freqMap = new HashMap<>();
        for (int num : nums) {
            freqMap.put(num, freqMap.getOrDefault(num, 0) + 1);
        }

        List<Integer> keys = new ArrayList<>(freqMap.keySet());
        int n = nums.length;
        // keys.sort((a, b) -> Integer.compare(freqMap.get(b), freqMap.get(a)));

        // int[] result = new int[k];
        // for (int i = 0; i < k; i++) {
        //     result[i] = keys.get(i);
        // }
        // return result;

        //----------Use Bucket Sort O(N)-------------
        List<Integer>[] buckets = new List[n - k + 2];
        for (int key : freqMap.keySet()) {
            int freq = freqMap.get(key);
            if(buckets[freq] == null){
                buckets[freq] = new ArrayList<>();
            }
            buckets[freq].add(key);
        }

        int result[] = new int[k];
        int idx = 0;
        for(int freq = buckets.length -1 ; freq >= 1 && idx <k ; freq--){
            if(buckets[freq] != null){
                for(int num : buckets[freq]){
                    result[idx++] = num;
                    if(idx == k){
                        return result;
                    }
                }
            }
        }
        return result;
    }
}
