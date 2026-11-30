class Solution {
    public int maxSubArray(int[] nums) {
        int best=nums[0];
        int currentsum =nums[0];
        int n = nums.length;
        for(int i=1;i<n;i++){
           currentsum = Math.max(nums[i],currentsum+nums[i]);
           best = Math.max(best,currentsum);
        } 
        return best;
    }
}