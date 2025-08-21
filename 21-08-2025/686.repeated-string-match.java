/*
 * @lc app=leetcode id=686 lang=java
 *
 * [686] Repeated String Match
 */

// @lc code=start
class Solution {

    public int repeatedStringMatch(String a, String b) {

        int rep = (int) Math.ceil((double) b.length() / a.length());
        if ((a.repeat(rep)).contains(b)) {
            return rep;
        } else if ((a.repeat(rep + 1)).contains(b)) {
            return rep + 1;
        } else {
            return -1;

        }
    }
}
// @lc code=end

