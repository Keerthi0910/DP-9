//https://leetcode.com/problems/longest-increasing-subsequence/
// Dp solution check in dp array the value from current and previous run and assign a value and every time update the max. Max is initialized with 1 since first comparsion we always have two and we are only adding 1 value 
// O(n) space complexity O(n2) time complexity
class Solution {
    public int lengthOfLIS(int[] nums) {
        int n = nums.length;
        int[] dp = new int[n];

        Arrays.fill(dp,1);
        int max = 1; 

        for(int i = 1; i< n ; i++){
            for(int j = 0 ; j <i ; j++){
                if(nums[i] > nums[j]){
                    dp[i] = Math.max(dp[i], dp[j]+1);
                    max = Math.max(max, dp[i]);
                }
            }
        }
        return max;
 0   }
}
