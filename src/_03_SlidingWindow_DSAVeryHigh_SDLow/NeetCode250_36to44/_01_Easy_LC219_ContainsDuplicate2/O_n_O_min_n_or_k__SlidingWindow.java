package _03_SlidingWindow_DSAVeryHigh_SDLow.NeetCode250_36to44._01_Easy_LC219_ContainsDuplicate2;

import java.util.HashSet;
import java.util.Set;

public class O_n_O_min_n_or_k__SlidingWindow {
    public static boolean containsNearbyDuplicate(int[] nums, int k) {

        //set: Stores elements currently inside the sliding window.
        Set<Integer> set = new HashSet<>();

        //left: Represents the starting index of the sliding window.
        int left = 0;

        //currIdx represents the right boundary of the sliding window.
        for (int currIdx = 0; currIdx < nums.length; currIdx++) {
            // 1. Shrink window if necessary
            if (currIdx - left > k) {
                set.remove(nums[left]);
                left++;
            }
            // 2. Check current element
            if (set.contains(nums[currIdx])) {
                return true;
            }
            // 3. Expand window
            set.add(nums[currIdx]);
        }
        return false;
    }

    public static void main(String args[]) {
        int[] nums = {7, 1, 2, 3, 1};
        int k = 3;
        System.out.println(containsNearbyDuplicate(nums, k));
    }
}