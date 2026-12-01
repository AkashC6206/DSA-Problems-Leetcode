class Solution {
    private static long gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    public static long lcm(int a, int b) {
        return (a / gcd(a, b)) * b;
    }
    public int nthUglyNumber(int n, int a, int b, int c) {
        long ab = lcm(a,b);
        long ac = lcm(a,c);
        long bc = lcm(b,c);
        long abc = lcm((int)ab,c);
        long lo = 1;
        long hi = 2000000000;
        while(lo<hi){
            long mid = (lo+hi) /2;
            long count = mid/a + mid/b + mid/c;
            count-= mid/ab+mid/bc+mid/ac;
            count+=mid/abc;

            if(count>=n){
                hi = mid;
            }
            else{
                lo = mid+1;
            }
        }
        return (int)lo;
    }
}