/*
 * @lc app=leetcode id=268 lang=java
 *
 * [268] Missing Number
 */

// @lc code=start
class Solution {
    public int missingNumber(int[] nums) {
     int n = nums.length;
     int tot = (n*(n+1))/2;
     int sum = 0;
     for(int x:nums){
        sum +=x;
     }
     return tot-sum;

    }
}
// @lc code=end

