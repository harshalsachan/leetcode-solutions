class Solution {
    public int subarraySum(int[] arr, int k) {
       int n = arr.length;
       HashMap <Integer,Integer> map = new HashMap<>();
       int prefixSum=0;
       int count = 0;

       map.put(0,1);

       for(int num : arr){
        prefixSum += num;
        int remove = prefixSum-k;
        if(map.containsKey(remove)){
            count+=map.get(remove);
        }
        map.put(prefixSum,map.getOrDefault(prefixSum,0)+1);
       }
       return count;
    }
}
