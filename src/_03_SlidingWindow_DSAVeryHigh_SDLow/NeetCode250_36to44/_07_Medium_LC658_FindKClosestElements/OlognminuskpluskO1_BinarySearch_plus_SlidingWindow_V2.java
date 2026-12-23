package _03_SlidingWindow_DSAVeryHigh_SDLow.NeetCode250_36to44._07_Medium_LC658_FindKClosestElements;

import java.util.ArrayList;
import java.util.List;

public class OlognminuskpluskO1_BinarySearch_plus_SlidingWindow_V2 {
    /*
    Time: O(log(n-k) + k)
    Auxiliary space: O(1) (excluding the result list, which takes O(k)).
     */
    public static List<Integer> findClosestElements(int[] arr, int k, int x) {
        int left = 0;
        int right = arr.length - k;
        while (left < right) {
            int mid = left + (right - left) / 2;
            if (x - arr[mid] > arr[mid + k] - x) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        List<Integer> result = new ArrayList<>();
        for (int i = left; i < left + k; i++) {
            result.add(arr[i]);
        }
        return result;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        int k = 4;
        int x = 3;
        List<Integer> result = findClosestElements(arr, k, x);
        System.out.println(result);
    }
}