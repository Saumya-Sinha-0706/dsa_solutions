class Solution {
    public int maxProfit(int[] nums) {
        if (nums == null || nums.length < 2) {
            return 0;
        }
        int i = 0, j = 0;
        int max = 0;
        while (j < nums.length - 1) {         
            while (i < nums.length - 1 && nums[i] >= nums[i + 1]) {
                i++;
            }
            j = i;
            while (j < nums.length - 1 && nums[j] <= nums[j + 1]) {
                j++;
            }
            max += nums[j] - nums[i];
            i = j + 1;
        }
        return max;
    }
}