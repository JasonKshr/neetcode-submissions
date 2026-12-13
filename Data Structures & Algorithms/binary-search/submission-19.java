class Solution {
    public int search(int[] nums, int target) {
        return helper(0, nums.length-1, nums, target);
    }

    public int helper(int left, int right, int[] nums, int target){
        int mid = (left + right)/2;
        
        if (left > right) return -1;
        if (nums[mid] == target) return mid;
        if (nums[mid] < target) return helper(mid+1, right, nums, target);
        if (nums[mid] > target) return helper(left, mid-1, nums, target);
        return -1;
    }
}
