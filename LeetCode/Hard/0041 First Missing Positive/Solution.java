class Solution {
    public int firstMissingPositive(int[] nums) {
        Arrays.sort(nums);
        int num = 1;
        int i =0;
        while(i < nums.length && nums[i] <= 0){
            i++;
        }
        
        for(; i<nums.length; i++){
            if(nums[i] < num) {
                continue;
            }
            if(nums[i] > num) {
                return num;
            }
            num++;
        }
        return num;
    }
}