class Solution {
    private long bin_exp(long base, long exp){
        if(exp==1) return base;
        long mod = 1000000007;
        long half = bin_exp(base,exp/2);
        long res = (half*half) % mod;
        if(exp%2==1) res = (res*base) % mod;
        return res;
    }
    public int countGoodNumbers(long n) {
        if(n==1) return 5;
        long res = bin_exp(20,n/2);
        if(n%2==1) res = (res*5)%1000000007;
        return (int)res;
    }
}