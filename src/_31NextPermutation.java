import java.util.*;

class _31NextPermutation {
    public static void main(String[] args) {
        int[] nums = {1, 2,3,4,5,4,3};   // direct input
        System.out.println("Original array: " + Arrays.toString(nums));

        _31NextPermutation obj = new _31NextPermutation();
        obj.nextPermutation(nums);

        System.out.println("Next permutation: " + Arrays.toString(nums));
    }
    public void nextPermutation(int[] nums) {
        int i = nums.length-2;
        while(i>=0 && nums[i]>=nums[i+1]){
            i--;
        }

        if(i>=0){
            int j=nums.length-1;
            while(j>=0 && nums[j]<=nums[i]){
                j--;
            }
            swap(nums, i, j);
        }
        reverse(nums, i+1);
    }

    // Swap
    public void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }

    // Utility: Reverse subarray in-place
    public void reverse(int[] nums, int start) {
        int end=nums.length-1;
        while (start< end) {
            swap(nums, start, end);
            start++;
            end--;
        }
    }
}
