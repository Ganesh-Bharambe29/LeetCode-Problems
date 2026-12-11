class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer> map=new HashMap<>();

        for(int i=0;i<nums.length;i++){
            map.put(nums[i],i);
        }

        for (int i = 0; i < operations.length; i++) {
            int num = operations[i][0];
            int rep = operations[i][1];

            int idx=map.get(num);

            map.remove(num);
            map.put(rep,idx);

            nums[idx]=rep;
        }

        return nums;
    }
}