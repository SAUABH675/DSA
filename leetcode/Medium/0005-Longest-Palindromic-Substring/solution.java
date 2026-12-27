// LeetCode Problem: Longest Palindromic Substring
// Link: https://leetcode.com/problems/longest-palindromic-substring/
// Difficulty: Medium
// Language: java

class Solution {
    public String longestPalindrome(String s) {

        String result="";
        for(int i=0; i<s.length(); i++){
            int left=i, right=i;
            while(left>=0 && right<s.length() && s.charAt(left)==s.charAt(right)){
                if(right - left+1 >result.length()){
                    result=s.substring(left, right+1);
                }
                left--;
                right++;
            }
            left=i;
            right=i+1;
            while(left>=0 && right<s.length() && s.charAt(left ) == s.charAt(right)){
                if(right -left +1>result.length()){
                    result=s.substring(left,right +1);

                }
                left--;
                right++;
            }
        }
        return result;
    }
}