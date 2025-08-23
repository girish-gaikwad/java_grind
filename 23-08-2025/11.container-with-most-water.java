/*
 * @lc app=leetcode id=11 lang=java
 *
 * [11] Container With Most Water
 */

// @lc code=start
class Solution {
    public int maxArea(int[] height) {
        
    int left = 0;
    int right = height.length - 1;
    int maxArea = 0;

    while (left < right) {
        int minHeight = height[left] < height[right] ? height[left] : height[right];
        int currentArea = minHeight * (right - left);
        if (currentArea > maxArea) {
            maxArea = currentArea;
        }

        
        if (height[left] < height[right]) {
            left++;
        } else {
            right--;
        }
    }

    return maxArea;


    }
}}
// @lc code=end

