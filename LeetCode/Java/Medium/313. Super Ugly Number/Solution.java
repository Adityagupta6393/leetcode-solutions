class Solution {
    public int nthSuperUglyNumber(int n, int[] primes) {
        int[] ugly = new int[n];
        ugly[0] = 1;
        int p = primes.length;
        int[] idx = new int[p];
        int uglyPrimeIdx = 0;
        for(int i=1; i<n; i++){
            long nextUgly = Integer.MAX_VALUE;
            for(int j=0; j<p; j++){
                nextUgly = Math.min(nextUgly,(long)ugly[idx[j]] * primes[j]);
            }
            ugly[i] = (int)nextUgly;
            for(int j=0; j<p; j++){
                if(nextUgly==ugly[idx[j]] * primes[j]) idx[j]++;
            }
        }

        return ugly[n-1];
    }
}