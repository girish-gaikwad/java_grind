/*
 * @lc app=leetcode id=242 lang=java
 *
 * [242] Valid Anagram
 */

// @lc code=start
class Solution {
    public boolean isAnagram(String s, String t) {

        char[] s1 = s.toCharArray();
        char[] s2 = t.toCharArray();

        Arrays.sort(s1);
        Arrays.sort(s2);

        // s = new String(s1);
        // t = new String(s2);

        // System.out.print(s);
        // System.out.print(t);
        // return s.equals(t);
        return Arrays.equals(s1,s2);

    }
}
// @lc code=end

