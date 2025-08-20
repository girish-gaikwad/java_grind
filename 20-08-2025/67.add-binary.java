/*
 * @lc app=leetcode id=67 lang=java
 *
 * [67] Add Binary
 */

// @lc code=start
class Solution {
    public String addBinary(String a, String b) {

        int temp = 0;
        StringBuilder s = new StringBuilder();
        for (int i = 0; i < Math.max(a.length(), b.length()); i++) {
            int bitA = i < a.length() ? a.charAt(a.length() - 1 - i) - '0' : 0;
            int bitB = i < b.length() ? b.charAt(b.length() - 1 - i) - '0' : 0;
            int sum = bitA + bitB + temp;
            s.append(sum % 2);
            temp = sum / 2;
        }
        if (temp != 0) {
            s.append(temp);
        }
        return s.reverse().toString();
    }
}
// @lc code=end

