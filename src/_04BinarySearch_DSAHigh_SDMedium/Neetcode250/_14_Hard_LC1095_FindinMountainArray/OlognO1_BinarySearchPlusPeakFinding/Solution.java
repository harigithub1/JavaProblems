package _04BinarySearch_DSAHigh_SDMedium.Neetcode250._14_Hard_LC1095_FindinMountainArray.OlognO1_BinarySearchPlusPeakFinding;

public class Solution {
    public int findInMountainArray(int target, MountainArray mountainArr) {
        int n = mountainArr.length();

        // Step 1: Find peak index
        int left = 0;
        int right = n - 1;
        int peak = -1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (mid < n - 1 &&
                    mountainArr.get(mid) < mountainArr.get(mid + 1)) {
                left = mid + 1;
            } else {
                peak = mid;
                right = mid - 1;
            }
        }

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
            MountainArray mountainArr,
            int target,
            int left,
            int right,
            boolean ascending
    ) {
        while (left <= right) {
            int mid = left + (right - left) / 2;
            int value = mountainArr.get(mid);
            if (ascending) {
                if (value < target) {
                    left = mid + 1;
                } else if (value > target){
                    right = mid - 1;
                } else{
                    return mid;
                }
            } else {
                if (value > target) {
                    left = mid + 1;
                } else if((value < target)) {
                    right = mid - 1;
                } else {
                    return mid;
                }
            }
        }
        return -1;
    }
}