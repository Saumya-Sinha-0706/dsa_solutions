
class Solution {

    public void merge(int[] nums, int low, int mid, int high) {

        int[] temp = new int[high - low + 1];

        int i = low;
        int j = mid + 1;
        int k = 0;

        // Compare elements from both halves
        while(i <= mid && j <= high) {

            if(nums[i] <= nums[j]) {
                temp[k] = nums[i];
                i++;
            }
            else {
                temp[k] = nums[j];
                j++;
            }

            k++;
        }

        // Copy remaining elements from left half
        while(i <= mid) {
            temp[k] = nums[i];
            i++;
            k++;
        }

        // Copy remaining elements from right half
        while(j <= high) {
            temp[k] = nums[j];
            j++;
            k++;
        }

        // Copy sorted elements back into original array
        for(int x = 0; x < temp.length; x++) {
            nums[low + x] = temp[x];
        }
    }

    public void sort(int[] nums, int low, int high) {

        if(low >= high) {
            return;
        }

        int mid = low + (high - low) / 2;

        sort(nums, low, mid);
        sort(nums, mid + 1, high);

        merge(nums, low, mid, high);
    }

    public int[] sortArray(int[] nums) {

        sort(nums, 0, nums.length - 1);

        return nums;
    }
}
