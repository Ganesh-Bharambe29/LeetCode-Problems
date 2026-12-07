class Solution {
    public int findNumbers(int[] nums) {
        int count=0;

        for(int i=0;i<nums.length;i++){
            if(isEvenDigit(nums[i])){
                count++;
            }
        }

        return count;
    }

    private boolean isEvenDigit(int n){
        int digit=0;

        while(n > 0){
            digit++;
            n /= 10;
        }

        return digit % 2 == 0;
    }
}