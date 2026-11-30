class Solution {
    public int maxSubarraySumCircular(int[] nums) {
       int n = nums.length;
       int maxsum = nums[0];
       int minsum = nums[0];
       int maxbest = nums[0];
       int minbest = nums[0];
       int totalsum =nums[0];
       for(int i=1;i<n;i++){
        totalsum+=nums[i];

        maxsum = Math.max(nums[i],nums[i]+maxsum);
        minsum =Math.min(nums[i],nums[i]+minsum);

        maxbest = Math.max(maxbest,maxsum);
        minbest = Math.min(minbest,minsum);
       }
        if(maxbest<0){
        return maxbest;
       }
       return Math.max(maxbest,totalsum-minbest);
    }
}