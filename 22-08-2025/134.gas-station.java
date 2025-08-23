/*
 * @lc app=leetcode id=134 lang=java
 *
 * [134] Gas Station
 */

// @lc code=start
class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {

        int totalCost = 0, n = cost.length;
        int ans = 0, currentGain = 0;
        boolean bool = false;

        for (int i = 0; i < n; i++) {
            totalCost += gas[i] - cost[i];
            currentGain += gas[i] - cost[i];
            if (currentGain < 0) {
                ans = i + 1;
                currentGain = 0;
            }
        }

        return totalCost < 0 ? -1 : ans;

    }
}
// @lc code=end

