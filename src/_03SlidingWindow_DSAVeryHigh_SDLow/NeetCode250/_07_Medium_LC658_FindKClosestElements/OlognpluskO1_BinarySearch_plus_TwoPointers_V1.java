package _03SlidingWindow_DSAVeryHigh_SDLow.NeetCode250._07_Medium_LC658_FindKClosestElements;

import java.util.ArrayList;
import java.util.List;

public class OlognpluskO1_BinarySearch_plus_TwoPointers_V1 {
    public static List<Integer> findClosestElements(int[] arr, int k, int x) {
        // Step 1: Find insertion position
        int low = 0;
        int high = arr.length;
        while (low < high) {
            int mid = low + (high - low) / 2;
            if (arr[mid] < x) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }
        // Step 2: Initialize two pointers
        int left = low - 1;
        int right = low;
        // Step 3: Expand until we select k elements
        while (right - left - 1 < k) {
            if (left < 0) {
                right++;
            } else if (right >= arr.length) {
                left--;
            } else if (x - arr[left] <= arr[right] - x) {
                left--;
            } else {
                right++;
            }
        }
        // Step 4: Build result
        List<Integer> result = new ArrayList<>();
        for (int i = left + 1; i < right; i++) {
            result.add(arr[i]);
        }
        return result;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        System.out.println(findClosestElements(arr, 4, 3));
    }
}