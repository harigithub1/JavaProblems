package _04BinarySearch_DSAHigh_SDMedium.Neetcode250._14_Hard_LC1095_FindinMountainArray;

public class OlognO1_BinarySearchPlusPeakFinding {

    /**
     * // This is MountainArray's API interface.
     * // You should not implement it, or speculate about its implementation
     * interface MountainArray {
     * public int get(int index);
     * public int length();
     * }
     */

    public int findInMountainArray(int target, MountainArray mountainArr) {
        int n = mountainArr.length();

        // Step 1: Find peak index
        int left = 0;
        int right = n - 1;

        while (left < right) {
            int mid = left + (right - left) / 2;
            if (mountainArr.get(mid) < mountainArr.get(mid + 1)) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        int peak = left;

        // Step 2: Search in ascending part
        int ans = binarySearch(
                mountainArr, target, 0, peak, true
        );
        if (ans != -1) {
            return ans;
        }

        // Step 3: Search in descending part
        return binarySearch(
                mountainArr, target, peak + 1, n - 1, false
        );
    }

    private int binarySearch(
            MountainArray arr,
            int target,
            int left,
            int right,
            boolean ascending
    ) {
        while (left <= right) {
            int mid = left + (right - left) / 2;
            int value = arr.get(mid);
            if (value == target) {
                return mid;
            }
            if (ascending) {
                if (value < target) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            } else {
                if (value > target) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }
        }
        return -1;
    }
}