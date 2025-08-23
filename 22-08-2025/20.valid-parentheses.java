/*
 * @lc app=leetcode id=20 lang=java
 *
 * [20] Valid Parentheses
 */

// @lc code=start
class Solution {
    public boolean isValid(String s) {
        Stack<Character> S = new Stack<>();
        char[] str = s.toCharArray();

        if (s.length() < 2) {
            return false;
        }

        for (char c : str) {
            if (c == '(' || c == '{' || c == '[') {
                S.push(c);
            } else if (!S.isEmpty() && (c == ')' || c == '}' || c == ']')) {
                char top = S.peek();
                if ((top == '(' && c == ')') ||
                        (top == '{' && c == '}') ||
                        (top == '[' && c == ']')) {
                    S.pop();
                } else {
                    return false;
                }
            } else {
                return false;
            }
        }

        return S.isEmpty();
    }
}
// @lc code=end

