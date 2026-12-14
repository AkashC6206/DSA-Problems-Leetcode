class Solution {
    public int[] sortArrayByParity(int[] nums) {
        int pos = 0;
        for(int idx = 0;idx<nums.length;idx++){
            if(nums[idx]%2 == 0){
                int temp = nums[idx];
                nums[idx] = nums[pos];
                nums[pos]= temp;
                pos++;
            }
        }
        return nums;
    }
}