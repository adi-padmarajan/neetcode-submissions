class Solution {
    public int search(int[] nums, int target) {
        return helper(nums, target, 0, nums.length - 1);
    }
    public int helper(int[] nums, int target, int start, int end){
        if(start > end){
            return -1;
        }
        int middle = start + (end - start) / 2;
        if(target == nums[middle]){
            return middle;
        }
        if(target < nums[middle]){
            return helper(nums, target, start, middle - 1);
        }
        return helper(nums, target, middle + 1, end);
    }
}
