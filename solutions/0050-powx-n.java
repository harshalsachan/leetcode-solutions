class Solution {
    public double myPow(double x, long n) {
        if(n<0){
            x=1/x;
            n=-n;
        }
        return poww(x,n);
    
    } 
    public double poww(double x , long n) {
        if(n==0) return 1;
        double half=poww(x,n/2);
        if(n % 2 != 0 )return  x * half*half;
        else {
        return half * half;
        }
    }
}
