class Solution {
    public int[] productExceptSelf(int[] nums) {

        if(nums.length < 2) return nums;

        int left[] = new int[nums.length];
        int leftSum = 1;
        for(int i = 0; i < left.length; i++){
            left[i] = nums[i]*leftSum;
            leftSum = left[i];
        }

        int right[] = new int[nums.length];
        int rightSum = 1;
        for(int i = right.length - 1; i >= 0; i--){
            right[i] = nums[i]*rightSum;
            rightSum = right[i];
        }

        for(int i = 0; i < nums.length; i++){
            if(i == 0){
                nums[i] = right[i+1];
                continue;
            }
            if(i == nums.length-1){
                nums[i] = left[i-1];
                continue;
            }
            nums[i] = left[i-1] * right[i+1];
        }

        return nums;
    }
}  
