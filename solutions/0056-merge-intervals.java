class Solution {
    public int[][] merge(int[][] intervals) {
       //sort by starting time 
       //compare its finishing time with  next starting time 
       //if a[i].finish <= a[i+1].start => merge
       Arrays.sort(intervals,(a,b) -> Integer.compare(a[0],b[0]));
       List<int[]> merged = new ArrayList<>();
       int[] current = intervals[0];
       merged.add(current);

       for(int interval[] : intervals){
        int nextStart = interval[0];
        int nextEnd = interval[1];

        if(nextStart <= current[1]) {//checking for updating previous
            current[1] = Math.max(current[1],nextEnd);
        }
        else {
            current = interval;
            merged.add(current);
        }
       }
       return merged.toArray(new int[merged.size()][]);
    }
}
