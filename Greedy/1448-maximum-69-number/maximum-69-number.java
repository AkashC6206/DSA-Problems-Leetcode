class Solution {
    public int maximum69Number (int num) {
        int max = num;
        int place = 1;
        while(num/place>0){
            int rem = (num/place)%10;
            int alt = 0;
            if(rem == 6){
                int rem1 = num/(place*10);
                int rem2 = num % place;
                alt = ( ( rem1 * 10 + 9) * place ) + rem2;
            }
            else{
                int rem1 = num/(place*10);
                int rem2 = num % place;
                alt = ( ( rem1 * 10 + 9) * place ) + rem2;
            }
            if(alt > max){
                max = alt;
            }
            place*=10;
        }
        return max;
    }
}