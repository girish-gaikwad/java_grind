/*
 * @lc app=leetcode id=75 lang=java
 *
 * [75] Sort Colors
 */

// @lc code=start
class Solution {
    public void sortColors(int[] nums) {

        int zeroInd = 0, twoInd = nums.length - 1, itr = 0;
        while (itr <= twoInd) {
            if (nums[itr] == 0) {
                int temp = nums[itr];
                nums[itr] = nums[zeroInd];
                nums[zeroInd] = temp;

                itr++;
                zeroInd++;
            } else if (nums[itr] == 1) {
                itr++;
            } else {
                int temp = nums[itr];
                nums[itr] = nums[twoInd];
                nums[twoInd] = temp;

                twoInd--;
            }
        }
    }
}
// @lc code=end

