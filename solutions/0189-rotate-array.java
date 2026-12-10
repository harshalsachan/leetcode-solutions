class Solution {
    public void rotate(int []ar,int k){
        int n = ar.length;
      k = k % n;
     reverse(ar,0,n-1);
     reverse(ar,0,k-1);
     reverse(ar,k,n-1);
    }
    public void reverse(int []ar,int start,int end){
        while(start<end){
            swap(ar,start++,end--);
        }
    }
    public void swap(int []ar,int first,int second){
       int temp = ar[second];
       ar[second] = ar[first];
       ar[first] = temp;
    }
}
