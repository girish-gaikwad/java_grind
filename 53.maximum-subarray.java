/*
 * @lc app=leetcode id=53 lang=java
 *
 * [53] Maximum Subarray
 */

// @lc code=start
class Solution {

    public int maxSubArray(int[] nums) {

        int currSum = 0, maxSum = nums[0];
        int n = nums.length;
        for (int i = 0; i < n; i++) {

            System.out.println("before ..." + maxSum);
            currSum += nums[i];
            System.out.println("crrSum ..." + currSum);
            if (maxSum < currSum) {
                maxSum = currSum;
            }
            if (currSum < 0) {
                currSum = 0;
            }
            System.out.println("after ..." + maxSum);
        }
        return maxSum;
    }
}
// @lc code=end

