class Solution {
     int mod = 1000000007;
    public int countGoodNumbers(long n) {
         if(n == 0 ) return 1;
         if(n == 1 ) return 5;
         // n >= 2 so
         long ans = 0 ;
         if(n % 2 != 0) {
             ans = (5L * pow(20, n / 2)) % mod;
         } else {
             ans = pow(20,n/2);
         }
         return (int)ans;

    }
     public long pow(long x , long n) {
        if(n==0) return 1;
        long half = pow(x,n/2);
        long temp = (half * half) % mod;
        if(n %2 == 0) {
           return temp;
        } else {
             return (x * temp) % mod;
        }
        
        
    }
}
