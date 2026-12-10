class Solution {
    public List<List<Integer>> threeSum(int[] ar) {

        List<List<Integer>> result = new ArrayList<>();

        int n = ar.length;
        Arrays.sort(ar);

        for(int i = 0 ; i < n-2 ; i++) {

            if(i > 0 && ar[i] == ar[i-1] ) {
                continue;
            }
            int left = i+1; int right = n-1;
            int sum = 0;
            while(left<right) {
                sum = ar[i] + ar[left] + ar[right] ;
                if(sum == 0) {
                   result.add(Arrays.asList(ar[i], ar[left], ar[right]));
                  
                  while(left < right && ar[left] == ar[left +1]) {
                    left++;
                  }

                  while(left < right && ar[right] == ar[right-1]) {
                    right--;
                  }

                  left++;
                  right--;
                  
                } else if (sum < 0) {
                    left++;
                } else {
                    right--;
                }
            }
        }
        return result;
       
    }
}
