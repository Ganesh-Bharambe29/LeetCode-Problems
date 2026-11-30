class Solution {
    public int dominantIndex(int[] nums) {
        int largest = 0;

        for (int i = 0; i < nums.length; i++) {
            largest = Math.max(largest, nums[i]);
        }

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != largest && largest < nums[i] * 2) {
                return -1;
            }
        }

        for (int i = 0; i < nums.length; i++) {
            if (largest == nums[i])
                return i;
        }

        return -1;

    }
}