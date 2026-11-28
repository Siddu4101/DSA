package org.example.patternVice.stack;

import lombok.extern.slf4j.Slf4j;

import java.util.Arrays;
import java.util.Stack;

@Slf4j
public class MonoTonicStackLogic {
    /*
     * Q: https://www.hellointerview.com/learn/code/stack/monotonic-stack
     *
        DESCRIPTION
        Given an array of integers, find the next greater element for each element in the array. The next greater element of an element x is the first element to the right of x that is greater than x. If there is no such element, then the next greater element is -1.
        Example
        Input: [102, 101, 103, 102, 104, 103]
        Output: [103, 103, 104, 104, -1, -1]
     * */
    public static void main(String[] args) {
        int[] nums = {105, 103, 104, 106};//{102, 101, 103, 102, 104, 103};
        log.info("The montonic stack for the given nums is {}", Arrays.toString(nextGreaterElementWithStack(nums.clone())));
    }

    /*
     * Approach: 01
     * 1. keep on pushing the index to the stack if the arr[stack.peek] > arr[newElement]
     * 2. once arr[newElement] > arr[stack.peek] pop previous index add the nextElement to those and push nextElement index to stack
     * 3. default the val -1 for the right most elements which don't have greater value right to them
     * */
    public static int[] nextGreaterElementWithStack(int[] nums) {

        Stack<Integer> stack = new Stack<>();/*keeps the track of the elements which needs to be filled with nextMax*/
        for (int i = 0; i < nums.length; i++) {
            while (!stack.isEmpty() && nums[i] > nums[stack.peek()]) { /*if found next max val fill it for all previous val which are lesser*/
                nums[stack.pop()] = nums[i];
            }
            stack.push(i); /*push the new element to find the next max for that*/
        }

        while (!stack.isEmpty())/*fill -1 for the right most elements which don't have max*/
            nums[stack.pop()] = -1;

        return nums;
    }
}
