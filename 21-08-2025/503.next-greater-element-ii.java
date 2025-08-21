/*
 * @lc app=leetcode id=503 lang=java
 *
 * [503] Next Greater Element II
 */

// @lc code=start
class Solution {

    public int[] nextGreaterElements(int[] nums) {
        int[] da = new int[nums.length * 2];
        int len = nums.length;
        int temp;
        for (int i = 0; i < len; i++) {
            da[i + len] = da[i] = nums[i];
        }
        for (int i = 0; i < len; i++) {
            temp = nums[i];
            nums[i] = -1;
            for (int j = i + 1; j < da.length; j++) {
                if (temp < da[j]) {
                    nums[i] = da[j];
                    break;
                }
            }
        }
        return nums;
    }
}
// @lc code=end

