package _04_BinarySearch_DSAHigh_SDMedium.Neetcode250_44to58._14_Hard_LC1095_FindinMountainArray.OlognO1_BinarySearchPlusPeakFinding;

public class Solution {
    public int findInMountainArray(int target, MountainArray mountainArray) {
        int n = mountainArray.length();

        // Step 1: Find peak index
        int left = 0;
        int right = n - 1;
        int peak = -1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (mid < n - 1 &&
                    mountainArray.get(mid) < mountainArray.get(mid + 1)) {
                left = mid + 1;
            } else {
                peak = mid;
                right = mid - 1;
            }
        }

        // Step 2: Search in ascending part
        int index = binarySearch(
                mountainArray, target, 0, peak, true
        );
        if (index != -1) {
            return index;
        }

        // Step 3: Search in descending part
        return binarySearch(
                mountainArray, target, peak + 1, n - 1, false
        );
    }

    private int binarySearch(
            MountainArray mountainArray,
            int target,
            int left,
            int right,
            boolean ascending
    ) {
        while (left <= right) {
            int mid = left + (right - left) / 2;
            int midValue = mountainArray.get(mid);
            if (ascending) {
                if (midValue < target) {
                    left = mid + 1;
                } else if (midValue > target){
                    right = mid - 1;
                } else{
                    return mid;
                }
            } else {
                if (midValue > target) {
                    left = mid + 1;
                } else if((midValue < target)) {
                    right = mid - 1;
                } else {
                    return mid;
                }
            }
        }
        return -1;
    }
}