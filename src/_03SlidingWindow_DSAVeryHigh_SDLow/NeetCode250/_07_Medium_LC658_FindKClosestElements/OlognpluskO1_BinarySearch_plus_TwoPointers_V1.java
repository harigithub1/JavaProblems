package _03SlidingWindow_DSAVeryHigh_SDLow.NeetCode250._07_Medium_LC658_FindKClosestElements;

import java.util.ArrayList;
import java.util.List;

public class OlognpluskO1_BinarySearch_plus_TwoPointers_V1 {
    public static List<Integer> findClosestElements(int[] nums, int k, int x) {
        // Step 1: Find insertion position, the insertion position is the final value of left after the Binary Search loop terminates.
        /*
        At termination:
            - right points to the last element smaller than x.
            - left points to the first element greater than or equal to x.
            That's why left represents the lower bound (insertion position).
         */
        int left = 0;
        int right = nums.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2; // {1, 2, 3, 4, 5}, mid index mid=2, x=3, k=4
            if (nums[mid] < x) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        int insertionPosition=left;
        // Step 2: Initialize two pointers
        /*
        Variable	        Original implementation
        windowLeft =>	    Next candidate on the left
        windowRight	=>      Next candidate on the right
        Selected range =>	windowLeft + 1 to windowRight - 1
        Window size	=>      windowRight - windowLeft - 1
         */
        int windowLeft = insertionPosition - 1; //Next candidate on the left
        int windowRight = insertionPosition; //Next candidate on the right
        // Step 3: Expand until we select k elements
        while (windowRight - windowLeft - 1 < k) { //means: Keep expanding the window while the number of selected elements is less than k.
            if (windowLeft < 0) {
                windowRight++; //This expands the window to the right. If the left side is exhausted, expand right.
            } else if (windowRight >= nums.length) {
                windowLeft--; //This expands the window to the left. Otherwise, if the right side is exhausted, expand left.
            } else if (x - nums[windowLeft] <= nums[windowRight] - x) {
                windowLeft--; //Why left? Because when distances are equal, the problem requires choosing the smaller element.
            } else {
                windowRight++;
            }
        }
        // Step 4: Build result
        List<Integer> result = new ArrayList<>();
        for (int i = windowLeft + 1; i < windowRight; i++) {
            result.add(nums[i]);
        }
        return result;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        System.out.println(findClosestElements(arr, 4, 3));
    }
}