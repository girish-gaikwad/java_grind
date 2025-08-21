/*
 * @lc app=leetcode id=121 lang=java
 *
 * [121] Best Time to Buy and Sell Stock
 */

// @lc code=start
class Solution {

    public int maxProfit(int[] prices) {
        int maxP = 0, n = prices.length;
        for (int bI = 0; bI < n - 1; bI++) {
            for (int sI = bI + 1; sI < n; sI++) {  // sell after buy
                int cP = prices[sI] - prices[bI];
                if (cP > maxP) {
                    maxP = cP;
                }
            }
        }
        return maxP;
    }
}

// @lc code=end

