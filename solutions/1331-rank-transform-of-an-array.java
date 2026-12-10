class Solution {
    public int[] arrayRankTransform(int[] arr) {
        int copyArray[] = arr.clone();
        Map <Integer,Integer> map = new HashMap<>();
        Arrays.sort(copyArray);
        int rank = 1 ;
        for(int key : copyArray) {
            if(map.get(key) == null) {
                map.put(key,rank++);
            }
        }

        for(int i = 0 ; i<arr.length ; i++) {
            arr[i] = map.get(arr[i]);
        }
        return arr;
    }
}
