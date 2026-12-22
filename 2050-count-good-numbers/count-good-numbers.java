class Solution {
    private int MOD = 1000000007;

    private long pow(long x, long p) {
        if (p == 0) {
            return 1;
        }

        long half = pow(x, p / 2) % MOD;
        long result = (half * half) % MOD;

        if (p % 2 != 0) {
            return (result * x) % MOD;
        }

        return result;
    }

    public int countGoodNumbers(long n) {
        long evenPos = (n + 1) / 2;
        long oddPos = (n / 2);

        long ans = (pow(5, evenPos) * pow(4, oddPos)) % MOD;
        return (int) ans;
    }
}