class Solution {
    public int subarraySum(int[] nums, int k) {
        int n = nums.length;
        HashMap<Integer, Integer> map = new HashMap<>();
        int prefixSum =0;
        int count = 0;
        for(int i =0;i<n;i++){
            prefixSum+=nums[i];
            
        }
    }
}