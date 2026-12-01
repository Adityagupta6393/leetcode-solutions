class Solution {
    public long gcd(long a, long b){
        while(b!=0){
            long rem = a % b;
            a = b;
            b = rem;
        }
        return a;
    }

    public long lcm(long a, long b){
        return (a / gcd(a, b)) * b;
    }
    public long count(long mid, int a, int b, int c){
        long ab = lcm(a,b);
        long bc = lcm(b, c);
        long ac = lcm(a, c);
        long abc = lcm(a, lcm(b, c));

        long total = mid/a + mid/b + mid/c - mid/ab - mid/bc - mid/ ac + mid/abc;

        return total;
    }

    public int nthUglyNumber(long n, int a, int b, int c) {
        long l = 1;
        long r = 2000000000L;

        while(l<r){
            long mid = l + (r - l)/2;

            long totalMul = count(mid, a, b, c);

            if(totalMul >= n){
                r = mid;
            }else{
                l = mid + 1;
            }
        }
        return (int)l;
    }
}