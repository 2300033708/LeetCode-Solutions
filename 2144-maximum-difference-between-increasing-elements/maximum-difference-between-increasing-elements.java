class Solution {
    public int maximumDifference(int[] nums) {
        int ans = -1;
        int n = nums.length;
        int low = nums[0];
        for(int i = 1; i < n; i++){
            if(low < nums[i]){
                ans = Math.max(ans,nums[i]-low);
            }
            if(nums[i] < low){
                low = nums[i];
            }
        }
        return ans;
    } }