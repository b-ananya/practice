class Solution {
    public int rob(int[] nums) {

        if (nums.length == 0) return 0;
        
        if (nums.length == 1) return nums[0];

        if (nums.length == 2) return Math.max(nums[0], nums [1]);

        int max1;
        int max2;

        max1 = nums[0];
        max2 = Math.max(nums[1], max1);

        for (int i = 2; i < nums.length - 1; i++) {
            int temp = Math.max(max2, max1 + nums[i]);
            max1 = max2;
            max2 = temp;
        }

        int rob1;
        int rob2;

        rob1 = nums[1];
        rob2 = Math.max(nums[2], rob1);

        for (int i = 3; i < nums.length; i++) {
            int temp = Math.max(rob2, rob1 + nums[i]);
            rob1 = rob2;
            rob2 = temp;
        }

        return Math.max(max2, rob2);


        
    }
}
