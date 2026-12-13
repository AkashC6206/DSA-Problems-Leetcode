class Solution {
    public String convertToBase7(int num) {
        int ans = 0;
        int place =1;
        while(num!=0){
            int rem = num%7;
            ans = rem*place + ans;
            num/=7;
            place*=10;
        }
        return String.valueOf(ans);
    }
}