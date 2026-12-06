class Solution {
    public int nthSuperUglyNumber(int n, int[] primes) {
        int k = primes.length;
        long[] dp = new long[n];
        int[] pointers = new int[k];
        
        dp[0] = 1;

        for (int i = 1; i < n; i++) {
            long minVal = Long.MAX_VALUE;
            
            // 1. Find the smallest next candidate across all primes
            for (int j = 0; j < k; j++) {
                long candidate = dp[pointers[j]] * primes[j];
                if (candidate < minVal) {
                    minVal = candidate;
                }
            }
            
            dp[i] = minVal;

            // 2. Advance pointers for all primes that produced minVal (avoids duplicates)
            for (int j = 0; j < k; j++) {
                if (dp[pointers[j]] * primes[j] == minVal) {
                    pointers[j]++;
                }
            }
        }

        return (int) dp[n - 1];
    }
}
