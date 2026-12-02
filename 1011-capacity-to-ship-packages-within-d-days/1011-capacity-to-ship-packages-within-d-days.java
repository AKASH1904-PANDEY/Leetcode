class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int total =0;
        int max =0;
        for(int w : weights){
        max = Math.max(max,w);
        total+=w;
        }
        int left =max;
        int right =total;
        int ans =max;
        while(left<=right){
            int mid = left+ (right-left)/2;
            int day = 1;
            int currentload = 0;
            for(int w : weights){
                if(currentload+w>mid){
                    day++;
                    currentload = w;
                }else{
                    currentload+=w;
                }
            }
            if(day<=days){
                ans = mid;
                right = mid-1;
            }else{
                left = mid+1;
            }
        }
        return ans;
    }
}