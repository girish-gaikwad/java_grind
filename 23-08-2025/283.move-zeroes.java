/*
 * @lc app=leetcode id=283 lang=java
 *
 * [283] Move Zeroes
 */

// @lc code=start
class Solution {
    public void moveZeroes(int[] nums) {
        List<Integer> l = new ArrayList<>();
        int numz = 0;
        for (int x : nums) {
            if (x != 0) {
                l.add(x);
            }
            if (x == 0) {
                numz++;
            }
        }
        for (int i = 0; i < numz; i++) {
            l.add(0);
        }
        for (int i = 0; i < nums.length; i++) {
            nums[i] = l.get(i);
        }
    }
}
// @lc code=end

