class Solution {
    public void sortColors(int[] nums) {
        int i =0;
        for(int j=0; j<nums.length ; j++ ){
            if(nums[j]==0){
                temp = nums[i];
                nums[i]=0;
                nums[j]=temp;\

            }
        }
    }
}