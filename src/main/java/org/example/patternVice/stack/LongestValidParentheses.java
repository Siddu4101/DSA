package org.example.patternVice.stack;

import java.util.Map;
import java.util.Stack;

public class LongestValidParentheses {
    /*
     * Q:https://leetcode.com/problems/longest-valid-parentheses/description/
     *32. Longest Valid Parentheses
Given a string containing just the characters '(' and ')', return the length of the longest valid (well-formed) parentheses substring.

Example 1:

Input: s = "(()"
Output: 2
Explanation: The longest valid parentheses substring is "()".

Example 2:
Input: s = ")()())"
Output: 4
Explanation: The longest valid parentheses substring is "()()".

Example 3:
Input: s = ""
Output: 0
     *
     * */

    public static void main(String[] args) {
        String s = "()(())";
        System.out.println("The longest valid paranthesis length is " + longestValidParentheses(s));
    }

    /*Approach 1:
     * 1. set max_count = 0 and a stack with -1 as a base (for start - 1) pos of the sub str
     * 2. if it is "(" push
     * 3. if it is ")" pop and cal max_count = max(max_count, current_pos - stack.peak) else stack is empty push
     * */

    /*
     * T: O(n)
     * S: O(n)
     * */
    private static int longestValidParentheses(String s) {
        Stack<Integer> stack = new Stack<>();
        int maxCount = 0;
        stack.push(-1); /*base pos for sub str start pos*/
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch == '(')
                stack.push(i);
            else {
                stack.pop(); /*to get pos - 1 */
                if (stack.isEmpty()) /*if stack is empty that is a new substr start pos so push it*/
                    stack.push(i);
                else {
                    int newSubStrSize = i - stack.peek(); /*start pos - 1 so popped before*/
                    maxCount = Math.max(maxCount, newSubStrSize);
                }
            }
        }
        return maxCount;
    }
}
