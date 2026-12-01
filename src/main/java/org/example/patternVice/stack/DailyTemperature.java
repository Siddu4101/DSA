package org.example.patternVice.stack;

import lombok.extern.slf4j.Slf4j;

import java.util.Arrays;
import java.util.Stack;

@Slf4j
public class DailyTemperature {
    /*
    Q:https://leetcode.com/problems/daily-temperatures/

    739. Daily Temperatures
    Given an array of integers temperatures represents the daily temperatures, return an array answer such that answer[i] is the number of days you have to wait after the ith day to get a warmer temperature. If there is no future day for which this is possible, keep answer[i] == 0 instead.
    Example 1:
    Input: temperatures = [73,74,75,71,69,72,76,73]
    Output: [1,1,4,2,1,1,0,0]

    Example 2:
    Input: temperatures = [30,40,50,60]
    Output: [1,1,1,0]

    Example 3:
    Input: temperatures = [30,60,90]
    Output: [1,1,0]
     */
    public static void main(String[] args) {
        int[] temperatures = {73, 74, 75, 71, 69, 72, 76, 73};
        log.info("The each day wait for the next warmer day is {}", Arrays.toString(dailyTemperatures(temperatures)));
    }


    /*
     * Approach: 01
     * 1. keep on pushing the index to the stack if the arr[stack.peek] > arr[newElement]
     * 2. once arr[newElement] > arr[stack.peek] pop previous index add the nextElement to those and push nextElement index to stack
     * 3. for the elements which left at the right most(left in stack) default them to 0
     * */

    /*
     * T: O(n)
     * S: O(n)
     * */
    public static int[] dailyTemperatures(int[] temperatures) {
        Stack<Integer> stack = new Stack<>();

        for (int i = 0; i < temperatures.length; i++) {
            while (!stack.isEmpty() && temperatures[i] > temperatures[stack.peek()]) /*if temp > previous day cal the day diff and add it to the arr*/
                temperatures[stack.peek()] = i - stack.pop();

            stack.push(i); /*if temp of future  day is lesser than the current day just push it to the stack*/
        }

        while (!stack.isEmpty()) /*for the days which don't have the warmer day in future default to 0*/
            temperatures[stack.pop()] = 0;

        return temperatures;
    }

}
