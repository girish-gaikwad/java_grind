/*
 * @lc app=leetcode id=58 lang=java
 *
 * [58] Length of Last Word
 */

// @lc code=start
class Solution {
    public int lengthOfLastWord(String s) {

        char[] ch = s.toCharArray();
        int count =0;
        boolean iscom = false;
        for(int i=ch.length-1;i>=0;i--){
            if(ch[i]==' ' && iscom == false){
                iscom = false;
                continue;
            }
            if(ch[i]!=' '){
            count ++;
            iscom = true;
            }
            if(ch[i]==' ' && iscom == true){
                break;
            }
        }
        return count;

    }
}
// @lc code=end

