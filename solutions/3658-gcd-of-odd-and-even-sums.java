class Solution {
    public int gcdOfOddEvenSums(int n) {
        //sumOdd = 1 3 5 7  formula = 2n-1  sum = n sqaure - n  sum = a+l * n/2
        //sumEven = 2 4 6 8

        int lastOdd = 2*n - 1;
        int lastEven = 2*n ;

        int sumOdd = (1 + lastOdd )* n/2; // 16
        int sumEven = (2 +lastEven) *n/2; // 20

        return gcd(sumOdd , sumEven);
    }

    public static int gcd(int a, int b) {
    while (b != 0) {
        int temp = b;
        b = a % b;
        a = temp;
    }
    return Math.abs(a); // Ensure positive result
}
}
