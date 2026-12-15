class Solution {
    public int maxSubArray(int[] nums) {
        //ist approch 
        // int maxSum = Integer.MIN_VALUE;
        // int sum = 0;
        // for(int i = 0;i< nums.length ;i++){
        //     sum += nums[i];
        //      maxSum = Math.max(sum,maxSum);
        //     if(sum < 0){
        //         sum = 0;
        //     }
            
        // }
        //2nd approach
        int currSum = nums[0];
        int maxSum = nums[0];
        for(int i = 1;i<nums.length ;i++){
            currSum = Math.max(nums[i], nums[i] + currSum);
            maxSum = Math.max(currSum, maxSum);
        }
        return maxSum;
    }
}