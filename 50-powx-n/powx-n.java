class Solution {
    private double helper(double x, long n) {
        if (n == 0)
            return 1.0;

        double half = helper(x, n / 2);
        double result = half * half;
        if (n % 2 == 1) {
            return result * x;
        }

        return result;
    }

    public double myPow(double x, int n) {
        long N = n;
        if (N < 0) {
            N = -N;
            return 1.0 / helper(x, N);
        }

        return helper(x, N);
    }
}