package _03_SlidingWindow_DSAVeryHigh_SDLow.NeetCode250_36to44._07_Medium_LC658_FindKClosestElements;

import java.util.ArrayList;
import java.util.List;

public class OlognpluskO1_BinarySearch_plus_TwoPointers_V1 {

    // Find insertion position using Binary Search
/*    public static int getInsertionPositionIndex(int[] nums, int x) {
        int left = 0;
        int right = nums.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] < x) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return left;
    }*/
    public static int getInsertionPositionIndex(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] < target) {
                left = mid + 1;
            } else if (nums[mid] > target) {
                right = mid - 1;
            } else {
                return mid;
            }
        }
        return left;
    }

    public static List<Integer> findClosestElements(int[] nums, int k, int x) {
        // Step 1: Find insertion position
        int insertionPositionIndex = getInsertionPositionIndex(nums, x);

        // Step 2: Initialize two pointers
        int windowLeft = insertionPositionIndex - 1;
        int windowRight = insertionPositionIndex;

        // Step 3: Expand until we select k elements
        while (windowRight - windowLeft - 1 < k) {
            if (windowLeft < 0) { // edge case

                //Important: here we are doing right index ++ because we are expanding. usually we do right-- while shrinking
                windowRight++;
            } else if (windowRight >= nums.length) { // edge case
                windowLeft--;
            } else if (x - nums[windowLeft] <= nums[windowRight] - x) {
                windowLeft--;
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