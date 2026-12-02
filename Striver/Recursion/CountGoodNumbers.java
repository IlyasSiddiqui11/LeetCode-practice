package Striver.Recursion;

public class CountGoodNumbers {
    static final long MOD = 1000000007L;
    public int countGoodNumbers(long n) {
        long even = (n + 1) /2;
        long odd = n / 2;

        long a = myPow(5, even);
        long b = myPow(4, odd);

        return (int)((a * b) % MOD);
    }
    public long myPow(long x, long n) {
        long ans = 1;

        while (n > 0) {
            if (n % 2 == 1) {
                ans *= x % MOD;
            }
            else{
                x *= x % MOD;
                n /= 2;
            }
        }
        return ans;
    }
}
